/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import service.impl.BookingServiceImpl;
import service.impl.CustomerServiceImpl;
import service.impl.RoomServiceImpl;
import service.impl.SignupServiceImpl;
import util.EmailService;

/**
 * Enhanced Server with Email OTP Support
 * Starts RMI server and binds all services including OTP functionality
 * 
 * @author cardine
 */
public class Server {
    public static void main(String[] args) {
        try {
            System.out.println("===================================================");
            System.out.println("  VOY GUESTHOUSE MANAGEMENT SYSTEM SERVER");
            System.out.println("===================================================");
            
            // Test EmailService configuration first
            System.out.println("🔧 Testing Email OTP Service...");
            boolean emailTest = EmailService.sendTestEmail("test@voyguesthouse.com");
            
            if (emailTest) {
                System.out.println("✅ Email OTP Service: READY");
            } else {
                System.out.println("⚠️  Email OTP Service: FAILED (continuing with console mode)");
            }
            
            // Configure RMI
            System.setProperty("java.rmi.server.hostname", "127.0.0.1");
            Registry theRegistry = LocateRegistry.createRegistry(6000);
            
            System.out.println("🚀 Starting RMI services...");
            
            // Bind all service implementations for Guesthouse Management System
            theRegistry.rebind("booking", new BookingServiceImpl());
            System.out.println("   ✓ BookingService bound");
            
            theRegistry.rebind("customer", new CustomerServiceImpl());
            System.out.println("   ✓ CustomerService bound");
            
            theRegistry.rebind("room", new RoomServiceImpl());
            System.out.println("   ✓ RoomService bound");
            
            theRegistry.rebind("signup", new SignupServiceImpl());
            System.out.println("   ✓ SignupService bound (with OTP support)");
            
            System.out.println("===================================================");
            System.out.println("  🎉 SERVER SUCCESSFULLY STARTED");
            System.out.println("===================================================");
            System.out.println("📡 Server Details:");
            System.out.println("   • Hostname: 127.0.0.1");
            System.out.println("   • Port: 6000");
            System.out.println("   • Protocol: RMI");
            System.out.println("");
            System.out.println("🔧 Available Services:");
            System.out.println("   • booking  : Booking management operations");
            System.out.println("   • customer : Customer management operations");
            System.out.println("   • room     : Room management operations");
            System.out.println("   • signup   : User authentication with OTP support");
            System.out.println("");
            System.out.println("🔐 Security Features:");
            System.out.println("   • Email OTP verification for registration");
            System.out.println("   • Secure login with OTP option");
            System.out.println("   • Password reset with email verification");
            System.out.println("   • Rate limiting and attempt tracking");
            System.out.println("");
            System.out.println("📧 OTP Configuration:");
            System.out.println("   • Mode: Console simulation (for testing)");
            System.out.println("   • OTP Length: 6 digits");
            System.out.println("   • Expiry Time: 5 minutes");
            System.out.println("   • Max Attempts: 3 per OTP");
            System.out.println("");
            System.out.println("📋 Usage Instructions:");
            System.out.println("   1. Run your client application");
            System.out.println("   2. Use signup/login forms");
            System.out.println("   3. OTP codes will appear in this console");
            System.out.println("   4. Copy OTP from console to client verification dialog");
            System.out.println("");
            System.out.println("===================================================");
            System.out.println("✨ Server is ready to accept client connections...");
            System.out.println("📺 Watch this console for OTP codes during testing");
            System.out.println("===================================================");
            
            // Keep the server running
            Thread.currentThread().join();
            
        } catch (Exception ex) {
            System.out.println("===================================================");
            System.out.println("  ❌ SERVER INITIALIZATION ERROR");
            System.out.println("===================================================");
            System.out.println("💥 Error Details:");
            System.out.println("   Message: " + ex.getMessage());
            System.out.println("   Type: " + ex.getClass().getSimpleName());
            System.out.println("");
            System.out.println("📋 Stack Trace:");
            ex.printStackTrace();
            System.out.println("");
            System.out.println("🔧 Troubleshooting Checklist:");
            System.out.println("   □ Port 6000 is not already in use");
            System.out.println("   □ Database connection is properly configured");
            System.out.println("   □ Hibernate configuration is correct");
            System.out.println("   □ All required JAR files are in classpath");
            System.out.println("   □ EmailService.java is in util package");
            System.out.println("   □ SignupServiceImpl has OTP methods implemented");
            System.out.println("");
            System.out.println("🔍 Common Solutions:");
            System.out.println("   • Kill any existing Java processes using port 6000");
            System.out.println("   • Check database connection in hibernate.cfg.xml");
            System.out.println("   • Verify all service implementations are compiled");
            System.out.println("   • Ensure util.EmailService class exists and compiles");
            System.out.println("");
            System.out.println("💡 Quick Fix Commands:");
            System.out.println("   Windows: netstat -ano | findstr :6000");
            System.out.println("   Linux/Mac: lsof -i :6000");
            System.out.println("===================================================");
            
            // Exit with error code
            System.exit(1);
        }
    }
    
    /**
     * Graceful shutdown hook
     */
    static {
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("\n===================================================");
            System.out.println("  🛑 SERVER SHUTDOWN INITIATED");
            System.out.println("===================================================");
            System.out.println("📴 Cleaning up resources...");
            System.out.println("✅ Server shutdown complete.");
            System.out.println("===================================================");
        }));
    }
}