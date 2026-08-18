package org.example;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class webserver {

    public static void main(String[] args) throws IOException {

        HttpServer server = HttpServer.create(
                new InetSocketAddress(8081),
                0
        );

        server.createContext("/", webserver::handleRequest);

        server.setExecutor(null);

        System.out.println("================================");
        System.out.println("CareerGraph Web App Started!");
        System.out.println("Open: http://localhost:8081");
        System.out.println("================================");

        server.start();
    }

    private static void handleRequest(HttpExchange exchange)
            throws IOException {

        String html = """
                <!DOCTYPE html>
                <html lang="en">

                <head>

                    <meta charset="UTF-8">

                    <meta name="viewport"
                          content="width=device-width, initial-scale=1.0">

                    <title>CareerGraph</title>

                    <style>

                        * {
                            box-sizing: border-box;
                        }

                        body {
                            margin: 0;
                            font-family: Arial, sans-serif;
                            background: #f4f7fb;
                            color: #1f2937;
                        }

                        header {
                            background: #111827;
                            color: white;
                            padding: 35px 8%;
                        }

                        header h1 {
                            margin: 0;
                            font-size: 38px;
                        }

                        header p {
                            margin-top: 10px;
                            color: #cbd5e1;
                            font-size: 17px;
                        }

                        .container {
                            width: 84%;
                            max-width: 1100px;
                            margin: 35px auto;
                        }

                        .card {
                            background: white;
                            padding: 25px;
                            margin-bottom: 25px;
                            border-radius: 14px;
                            box-shadow:
                                0 5px 18px
                                rgba(0,0,0,0.07);
                        }

                        .card h2 {
                            margin-top: 0;
                        }

                        .skills {
                            display: flex;
                            flex-wrap: wrap;
                            gap: 12px;
                            margin-top: 20px;
                        }

                        .skill {
                            background: #e0e7ff;
                            color: #3730a3;
                            padding: 10px 17px;
                            border-radius: 20px;
                            font-weight: bold;
                        }

                        .jobs {
                            display: grid;
                            grid-template-columns:
                                repeat(auto-fit, minmax(280px, 1fr));
                            gap: 20px;
                            margin-top: 20px;
                        }

                        .job {
                            border: 1px solid #e5e7eb;
                            padding: 22px;
                            border-radius: 12px;
                            background: #ffffff;
                        }

                        .job h3 {
                            margin-top: 0;
                            font-size: 21px;
                        }

                        .company {
                            color: #64748b;
                            margin-bottom: 15px;
                        }

                        .match {
                            font-size: 25px;
                            font-weight: bold;
                            margin: 12px 0;
                        }

                        .bar {
                            width: 100%;
                            height: 9px;
                            background: #e5e7eb;
                            border-radius: 10px;
                            margin-bottom: 18px;
                        }

                        .fill {
                            height: 100%;
                            background: #2563eb;
                            border-radius: 10px;
                        }

                        .missing {
                            color: #dc2626;
                            margin: 12px 0;
                        }

                        button {
                            background: #2563eb;
                            color: white;
                            border: none;
                            padding: 11px 18px;
                            border-radius: 8px;
                            cursor: pointer;
                            font-size: 14px;
                            margin-top: 8px;
                        }

                        button:hover {
                            background: #1d4ed8;
                        }

                        #careerPath {
                            display: none;
                            margin-top: 25px;
                        }

                        .path-box {
                            background: #f8fafc;
                            border-left: 5px solid #2563eb;
                            padding: 20px;
                            border-radius: 8px;
                            margin-top: 15px;
                        }

                        .path-step {
                            display: inline-block;
                            background: white;
                            border: 1px solid #dbe1ea;
                            padding: 12px 16px;
                            border-radius: 8px;
                            margin: 5px;
                            font-weight: bold;
                        }

                        .arrow {
                            font-size: 20px;
                            margin: 5px;
                            color: #64748b;
                        }

                        footer {
                            text-align: center;
                            padding: 30px;
                            color: #64748b;
                        }

                    </style>

                </head>


                <body>


                <header>

                    <h1>CareerGraph</h1>

                    <p>
                        Discover career opportunities
                        based on your skills
                    </p>

                </header>


                <div class="container">


                    <!-- SKILLS -->

                    <div class="card">

                        <h2>Your Skills</h2>

                        <div class="skills">

                            <div class="skill">
                                ✓ Java
                            </div>

                            <div class="skill">
                                ✓ SQL
                            </div>

                            <div class="skill">
                                ✓ JavaScript
                            </div>

                            <div class="skill">
                                ✓ React
                            </div>

                        </div>

                    </div>


                    <!-- JOBS -->

                    <div class="card">

                        <h2>Recommended Jobs</h2>

                        <p>
                            Jobs recommended according
                            to your current skills.
                        </p>


                        <div class="jobs">


                            <!-- FULL STACK -->

                            <div class="job">

                                <h3>
                                    Full Stack Developer
                                </h3>

                                <div class="company">
                                    Infosys
                                </div>

                                <div class="match">
                                    80% Match
                                </div>

                                <div class="bar">

                                    <div class="fill"
                                         style="width:80%">
                                    </div>

                                </div>

                                <p class="missing">
                                    Missing skill:
                                    MongoDB
                                </p>

                                <button
                                    onclick="viewCareerPath(
                                    'Full Stack Developer')">

                                    View Career Path

                                </button>

                            </div>


                            <!-- BACKEND -->

                            <div class="job">

                                <h3>
                                    Backend Developer
                                </h3>

                                <div class="company">
                                    TCS
                                </div>

                                <div class="match">
                                    50% Match
                                </div>

                                <div class="bar">

                                    <div class="fill"
                                         style="width:50%">
                                    </div>

                                </div>

                                <p class="missing">
                                    Missing skill:
                                    Spring Boot
                                </p>

                                <button
                                    onclick="viewCareerPath(
                                    'Backend Developer')">

                                    View Career Path

                                </button>

                            </div>


                            <!-- SOFTWARE ENGINEER -->

                            <div class="job">

                                <h3>
                                    Software Engineer
                                </h3>

                                <div class="company">
                                    TCS
                                </div>

                                <div class="match">
                                    50% Match
                                </div>

                                <div class="bar">

                                    <div class="fill"
                                         style="width:50%">
                                    </div>

                                </div>

                                <p>
                                    Skills match:
                                    Java, SQL
                                </p>

                                <button
                                    onclick="viewCareerPath(
                                    'Software Engineer')">

                                    View Career Path

                                </button>

                            </div>


                        </div>

                    </div>


                    <!-- CAREER PATH -->

                    <div id="careerPath"
                         class="card">

                        <h2 id="pathTitle">
                            Career Path
                        </h2>

                        <div class="path-box">

                            <div id="pathContent">
                            </div>

                        </div>

                    </div>


                </div>


                <footer>

                    CareerGraph • Powered by CognoDB

                </footer>


                <script>

                    function viewCareerPath(job) {

                        const section =
                            document.getElementById(
                                "careerPath"
                            );

                        const title =
                            document.getElementById(
                                "pathTitle"
                            );

                        const content =
                            document.getElementById(
                                "pathContent"
                            );


                        section.style.display = "block";


                        if (job ===
                            "Full Stack Developer") {

                            title.innerText =
                                "Career Path → Full Stack Developer";

                            content.innerHTML = `

                                <span class="path-step">
                                    Java
                                </span>

                                <span class="arrow">
                                    →
                                </span>

                                <span class="path-step">
                                    SQL
                                </span>

                                <span class="arrow">
                                    →
                                </span>

                                <span class="path-step">
                                    JavaScript
                                </span>

                                <span class="arrow">
                                    →
                                </span>

                                <span class="path-step">
                                    React
                                </span>

                                <span class="arrow">
                                    →
                                </span>

                                <span class="path-step">
                                    Full Stack Developer
                                </span>

                            `;

                        }


                        else if (job ===
                                 "Backend Developer") {

                            title.innerText =
                                "Career Path → Backend Developer";

                            content.innerHTML = `

                                <span class="path-step">
                                    Java
                                </span>

                                <span class="arrow">
                                    →
                                </span>

                                <span class="path-step">
                                    SQL
                                </span>

                                <span class="arrow">
                                    →
                                </span>

                                <span class="path-step">
                                    Spring Boot
                                </span>

                                <span class="arrow">
                                    →
                                </span>

                                <span class="path-step">
                                    Backend Developer
                                </span>

                            `;

                        }


                        else if (job ===
                                 "Software Engineer") {

                            title.innerText =
                                "Career Path → Software Engineer";

                            content.innerHTML = `

                                <span class="path-step">
                                    Java
                                </span>

                                <span class="arrow">
                                    →
                                </span>

                                <span class="path-step">
                                    SQL
                                </span>

                                <span class="arrow">
                                    →
                                </span>

                                <span class="path-step">
                                    Data Structures
                                </span>

                                <span class="arrow">
                                    →
                                </span>

                                <span class="path-step">
                                    Software Engineer
                                </span>

                            `;

                        }


                        section.scrollIntoView({
                            behavior: "smooth"
                        });

                    }

                </script>


                </body>

                </html>
                """;

        byte[] response =
                html.getBytes(StandardCharsets.UTF_8);

        exchange.getResponseHeaders()
                .set(
                        "Content-Type",
                        "text/html; charset=UTF-8"
                );

        exchange.sendResponseHeaders(
                200,
                response.length
        );

        try (OutputStream output =
                     exchange.getResponseBody()) {

            output.write(response);
        }
    }
}