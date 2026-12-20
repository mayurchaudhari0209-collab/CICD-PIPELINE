package com.example.demoapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class DemoAppApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoAppApplication.class, args);
    }

    @GetMapping(value = "/", produces = MediaType.TEXT_HTML_VALUE)
    public String home() {
        return """
                <!DOCTYPE html>
                <html lang="en">
                <head>
                    <meta charset="UTF-8">
                    <meta name="viewport" content="width=device-width, initial-scale=1.0">
                    <title>BuildWithMayur | Jenkins CI/CD DemoApp</title>
                    <style>
                        * { margin: 0; padding: 0; box-sizing: border-box; font-family: Arial, sans-serif; }
                        body {
                            min-height: 100vh;
                            display: flex;
                            align-items: center;
                            justify-content: center;
                            padding: 24px;
                            color: #ffffff;
                            background: linear-gradient(135deg, #0f172a, #1e3a8a 55%, #0ea5e9);
                        }
                        .card {
                            width: 100%;
                            max-width: 820px;
                            padding: 42px 34px;
                            text-align: center;
                            background: rgba(255, 255, 255, 0.10);
                            border: 1px solid rgba(255, 255, 255, 0.25);
                            border-radius: 24px;
                            box-shadow: 0 24px 60px rgba(0, 0, 0, 0.35);
                        }
                        .badge {
                            display: inline-block;
                            padding: 8px 16px;
                            margin-bottom: 20px;
                            border-radius: 999px;
                            background: #22c55e;
                            font-weight: bold;
                            font-size: 14px;
                        }
                        h1 { font-size: clamp(34px, 6vw, 56px); margin-bottom: 14px; }
                        p { font-size: 18px; line-height: 1.6; color: #dbeafe; }
                        .pipeline {
                            display: flex;
                            flex-wrap: wrap;
                            justify-content: center;
                            gap: 10px;
                            margin-top: 30px;
                        }
                        .step {
                            padding: 10px 14px;
                            border-radius: 12px;
                            background: rgba(15, 23, 42, 0.65);
                            border: 1px solid rgba(255, 255, 255, 0.22);
                            font-weight: bold;
                        }
                        .arrow { align-self: center; color: #7dd3fc; font-weight: bold; }
                        .footer { margin-top: 30px; font-size: 15px; color: #bfdbfe; }
                    </style>
                </head>
                <body>
                    <main class="card">
                        <div class="badge">Application is Running</div>
                        <h1>BuildWithMayur</h1>
                        <p>Jenkins CI/CD DemoApp deployed successfully on Kubernetes.</p>

                        <div class="pipeline">
                            <span class="step">GitHub</span><span class="arrow">&rarr;</span>
                            <span class="step">Jenkins</span><span class="arrow">&rarr;</span>
                            <span class="step">Maven</span><span class="arrow">&rarr;</span>
                            <span class="step">SonarQube</span><span class="arrow">&rarr;</span>
                            <span class="step">Docker Hub</span><span class="arrow">&rarr;</span>
                            <span class="step">Kubernetes</span>
                        </div>

                        <p class="footer">Complete CI/CD Pipeline by Mayur Chaudhari</p>
                    </main>
                </body>
                </html>
                """;
    }
}
