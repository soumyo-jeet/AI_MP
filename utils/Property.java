package utils;

import java.util.Properties;
public class Property {
    public static String getSysInfo(){
        StringBuilder info=new StringBuilder();

        Properties prop=System.getProperties();
        Runtime runtime=Runtime.getRuntime();
        info.append("System Information\n\n");
        info.append("OS Name: ").append(prop.getProperty("os.name")).append("\n");
        info.append("OS Version: ").append(prop.getProperty("os.version")).append("\n");
        info.append("Architecture: ").append(prop.getProperty("os.arch")).append("\n");

        // Java Information
        info.append("\nJAVA INFORMATION\n");
        info.append("Java Version: ").append(prop.getProperty("java.version")).append("\n");
        info.append("Java Vendor: ").append(prop.getProperty("java.vendor")).append("\n");
        info.append("JVM Name: ").append(prop.getProperty("java.vm.name")).append("\n");
        info.append("JVM Version: ").append(prop.getProperty("java.vm.version")).append("\n");


        // Memory Information (JVM Heap)
        long totalMemory = runtime.totalMemory() / (1024 * 1024);
        long freeMemory = runtime.freeMemory() / (1024 * 1024);
        long maxMemory = runtime.maxMemory() / (1024 * 1024);
        long usedMemory = totalMemory - freeMemory;

        info.append("\nJVM MEMORY INFORMATION\n");
        info.append("Allocated : ").append(totalMemory).append(" MB\n");
        info.append("Used: ").append(usedMemory).append(" MB\n");
        info.append("Free: ").append(freeMemory).append(" MB\n");
        info.append("Maximum Heap: ").append(maxMemory).append(" MB\n");

        // Processor Information
        info.append("\nPROCESSOR INFORMATION\n");
        info.append("Available CPUs: ").append(runtime.availableProcessors()).append("\n");

        return info.toString();

    }
}
