package com.store.util;

import java.io.File;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
public class Hooks extends Base {

	private WebDriver driver;
	private Properties prop;
	//private Base driverBase;

	private static final Logger logger = LogManager.getLogger(Hooks.class);
	//runs before each scenario
	@Before
	public void setup(Scenario scenario) {
		logger.info("========== Iniciando escenario: {} ==========", scenario.getName());

		prop = Reader.getAllProperties();
		String browser = prop.getProperty("browser");
		String url = prop.getProperty("url");

		logger.info("Propiedades leídas. Browser='{}', URL='{}'", browser, url);

		driver = loadDriver(browser);
		driver.get(url);

		logger.info("Navegador iniciado y navegando a la URL inicial.");
	}

	@After
	public void tearDown(Scenario scenario) {

		try {
			if (scenario.isFailed()) {
				logger.error("El escenario ha FALLADO: {}", scenario.getName());
				String screenName = scenario.getName().replaceAll(" ", "_");
				final byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
				scenario.attach(screenshot, "image/png", screenName);
				logger.info("Screenshot adjuntado al escenario: {}", screenName);

				// 2) Guardar en carpeta local
				File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
				File dest = new File("target/screenshots/" + screenName + ".png");
				dest.getParentFile().mkdirs();
				FileUtils.copyFile(src, dest);
				logger.info("Screenshot guardado en: {}", dest.getAbsolutePath());
			}else {
				logger.info("El escenario ha PASADO: {}", scenario.getName());
			}
		} catch (Exception e) {
			logger.error("Error en tearDown del escenario {}: {}", scenario.getName(), e.getMessage(), e);
		} finally {
	        Reader.cleanUp();
			logger.info("Cerrando el navegador.");
			driver.quit();
		}
		logger.info("========== Fin del escenario: {} ==========", scenario.getName());
	}
}
