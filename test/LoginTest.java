
import Login.HelloFX;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;
import static junit.framework.TestCase.assertEquals;
import static junit.framework.TestCase.assertFalse;
import static junit.framework.TestCase.assertTrue;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 * Unit test for authentication state and database configuration persistence
 * Test library: JUnit 4.13.2.
 * @author samuel
 * @version 1.0
 * @since 01/12/2026
 */
public class LoginTest {
    
    private static final String CONFIG_FILE = "configuracion.db.properties";
    
    @Before
    public void setUp() {
        HelloFX.isValidated.set(false);
        File cfg = new File(CONFIG_FILE);
        if (cfg.exists()) {
            cfg.delete();
        }
    }
    
    @After
    public void tearDown() {
        HelloFX.isValidated.set(false);
        File cfg = new File(CONFIG_FILE);
        if (cfg.exists()) {
            cfg.delete();
        }
    }
    
    @Test
    public void inicialNoAutenticado() {
        assertFalse(HelloFX.isAuthenticated());
        assertFalse(HelloFX.isValidated.get());
    }
    
    @Test
    public void cambiarEstadoAlValidarUsuario() {
        HelloFX.isValidated.set(true);
        assertTrue(HelloFX.isAuthenticated());
        
        HelloFX.isValidated.set(false);
        assertFalse(HelloFX.isAuthenticated());
    }
    
    @Test
    public void guardaYLeePropiedadesDeConexion() throws IOException {
        Properties props = new Properties();
        props.setProperty("db.user", "root");
        props.setProperty("db.password", "1234");
        props.setProperty("db.name", "login_db");
        props.setProperty("db.table", "usuarios");
        props.setProperty("db.field.user", "username");
        props.setProperty("db.field.password", "password");
        props.setProperty("ip.Name", "localhost");
        
        
        try (FileOutputStream out = new FileOutputStream(CONFIG_FILE)){
            props.store(out, "Test config");
        } 
        
        File cfg = new File(CONFIG_FILE);
        assertTrue(cfg.exists());
        
        Properties prop = new Properties();
        try (FileInputStream in = new FileInputStream(CONFIG_FILE)){
            prop.load(in);
        } 
        
        
        assertEquals("root", prop.getProperty("db.user"));
        assertEquals("1234", prop.getProperty("db.password"));
        assertEquals("login_db", prop.getProperty("db.name"));
        assertEquals("usuarios", prop.getProperty("db.table"));
        assertEquals("username", prop.getProperty("db.field.user"));
        assertEquals("password", prop.getProperty("db.field.password"));
        assertEquals("localhost", prop.getProperty("ip.Name"));
    }
    
    @Test
    public void sobreescribirConfiguracionExistente() throws IOException {
        Properties first = new Properties();
        first.setProperty("ip.Name", "192.168.1.10");
        
        try (FileOutputStream out = new FileOutputStream(CONFIG_FILE)){
            first.store(out, "First config");
        } 
        
        Properties second = new Properties();
        first.setProperty("ip.Name", "127.0.0.1");
        
        try (FileOutputStream out = new FileOutputStream(CONFIG_FILE)){
            first.store(out, "Updated config");
        }
        
        Properties prop = new Properties();
        try (FileInputStream in = new FileInputStream(CONFIG_FILE)){
            prop.load(in);
        } 
        
        assertEquals("127.0.0.1", prop.getProperty("ip.Name"));
        
        
    }
    
    
}
