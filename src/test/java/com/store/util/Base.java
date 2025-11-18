package com.store.util;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
public class Base {

	public int TIME_OUT = 10;
	public int TIME_EXPECTED_CONDITIONS = 15;

	public static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

	//WebDriver driver;
	// ---> Logger de esta clase
	private static final Logger logger = LogManager.getLogger(Base.class);

    public WebDriver loadDriver(String browser) {

		logger.info("Iniciando WebDriver. Navegador solicitado: {}", browser);

		if (browser == null) {
			logger.warn("El parámetro 'browser' es null. Se usará CHROME por defecto.");
			browser = "CHROME";
		}

		try {


			if (browser.equalsIgnoreCase("Chrome")) {
				ChromeOptions options = new ChromeOptions();
				options.addArguments("--remote-allow-origins=*");
				driver.set(new ChromeDriver(options));
				logger.info("Instancia de ChromeDriver creada correctamente.");

			} else if (browser.equalsIgnoreCase("FIREFOX")) {

				driver.set(new FirefoxDriver());
				logger.info("Instancia de FirefoxDriver creada correctamente.");

			} else if (browser.equalsIgnoreCase("EDGE")) {

				driver.set(new EdgeDriver());
				logger.info("Instancia de EdgeDriver creada correctamente.");
			} else {
				logger.error("Navegador '{}' no reconocido. No se pudo inicializar WebDriver.", browser);
				System.out.println("Undefined Browser");
			}

			returnDriver().manage().deleteAllCookies();
			returnDriver().manage().window().maximize();
			returnDriver().manage().timeouts().pageLoadTimeout(Duration.ofSeconds(TIME_OUT));
			returnDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(TIME_EXPECTED_CONDITIONS));

			logger.info("Configuración del navegador completada. pageLoadTimeout={}s, implicitWait={}s",
					TIME_OUT, TIME_EXPECTED_CONDITIONS);

			return returnDriver();

	} catch (Exception e) {
		logger.error("Error al inicializar el WebDriver para el navegador {}: {}", browser, e.getMessage(), e);
		// re-lanzamos para que el test falle visiblemente
		throw e;
	}
	}

	public static synchronized WebDriver returnDriver() {
		return driver.get();
	}
}
