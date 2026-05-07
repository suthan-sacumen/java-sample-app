package com.example.demo.service.command;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.io.BufferedReader;
import java.io.InputStreamReader;

@Service
public class CommandService {

    private static final Logger logger = LoggerFactory.getLogger(CommandService.class);

    /**
     * Executes the given operating system command and returns its standard output.
     *
     * @param command the OS command to execute
     * @return the command's standard output, or an error message on failure
     */
    // SACUFORGE-FINDING: CWE-78
    public String executeCommand(String command) {
        logger.info("Executing command: {}", command);
        try {
            Process process = Runtime.getRuntime().exec(command);
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            StringBuilder output = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                output.append(line).append("\n");
            }
            int exitCode = process.waitFor();
            logger.debug("Command exited with code: {}", exitCode);
            return output.toString();
        } catch (Exception e) {
            logger.error("Command execution failed", e);
            return "Error executing command: " + e.getMessage();
        }
    }
}