import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();
            driver.get("https://www.demoblaze.com/");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

            System.out.println("=== INICIO DE PRUEBAS DEMOBLAZE ===");

            System.out.println("\nEjecutando TC-CART-01: Agregar producto 'Samsung galaxy s6'...");

            wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Samsung galaxy s6"))).click();

            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Add to cart']"))).click();

            wait.until(ExpectedConditions.alertIsPresent());
            Alert alert = driver.switchTo().alert();
            String alertText = alert.getText();
            if(alertText.contains("Product added")){
                System.out.println("  -> Alerta validada: " + alertText);
            }
            alert.accept();

            driver.findElement(By.id("cartur")).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//td[text()='Samsung galaxy s6']")));
            System.out.println("  -> TC-CART-01 EXITOSO: Samsung galaxy s6 está en el carrito.");

            System.out.println("\nEjecutando TC-CART-02: Agregar segundo producto 'Nokia lumia 1520'...");

            driver.findElement(By.partialLinkText("Home")).click();

            wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Nokia lumia 1520"))).click();

            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Add to cart']"))).click();

            wait.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();

            driver.findElement(By.id("cartur")).click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//td[text()='Samsung galaxy s6']")));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//td[text()='Nokia lumia 1520']")));

            System.out.println("  -> TC-CART-02 EXITOSO: Ambos productos (Samsung y Nokia) están en el carrito.");

             System.out.println("\nEjecutando TC-CART-03: Eliminar 'Nokia lumia 1520'...");

            WebElement nokiaRow = driver.findElement(By.xpath("//td[text()='Nokia lumia 1520']/.."));
            WebElement deleteLink = nokiaRow.findElement(By.xpath(".//a[text()='Delete']"));
            deleteLink.click();

            wait.until(ExpectedConditions.stalenessOf(nokiaRow));

            System.out.println("  -> TC-CART-03 EXITOSO: Producto eliminado.");


            System.out.println("\nEjecutando TC-CART-04: Validar persistencia tras recargar...");

            driver.navigate().refresh();

            wait.until(ExpectedConditions.presenceOfElementLocated(By.className("success")));

            WebElement samsungItem = driver.findElement(By.xpath("//td[text()='Samsung galaxy s6']"));
            if(samsungItem.isDisplayed()){
                System.out.println("  -> TC-CART-04 EXITOSO: El carrito persiste después del refresh.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}