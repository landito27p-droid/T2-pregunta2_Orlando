package steps;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.OutputType;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;

public class GlobalSteps {

    public static WebDriver driver;

    // Guardar capturas
    public static void tomarCaptura(String nombre) {

        try {
            Path carpeta = Paths.get("screenshots");

            Files.createDirectories(carpeta);

            File captura = driver.getScreenshotAs(
                    OutputType.FILE
            );

            Files.copy(
                    captura.toPath(),
                    carpeta.resolve(nombre),
                    java.nio.file.StandardCopyOption.REPLACE_EXISTING
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Configuración del WebDriver
    @Before
    public void setup() {

        // Inicializar Chrome
        driver = new ChromeDriver();

        // Maximizar ventana
        driver.manage().window().maximize();

        // Eliminar cookies
        driver.manage().deleteAllCookies();

        // Espera implícita de 10 segundos
        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(10));

        // Abrir página HTML
        File archivo = new File(
                "src/test/resources/login_acmebank.html"
        );

        driver.get(archivo.toURI().toString());

        // Screenshot de configuración
        tomarCaptura("configuracion.png");
    }

    // Cerrar navegador
    @After
    public void teardown() {

        if (driver != null) {

            // Screenshot antes de cerrar
            tomarCaptura("cerrar_sesion.png");

            // Cerrar WebDriver
            driver.quit();
        }
    }
}
