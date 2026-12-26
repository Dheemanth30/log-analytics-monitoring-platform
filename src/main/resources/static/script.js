async function loadDashboard() {

    try {

        const response = await fetch("/api/logs");

        if (!response.ok) {
            throw new Error("Unable to fetch API logs");
        }

        const logs = await response.json();

        updateDashboard(logs);

    } catch (error) {

        console.error("Dashboard Error:", error);

    }
}


function updateDashboard(logs) {

    // 1. OVERALL STATISTICS

    const totalRequests = logs.length;

    const successfulRequests = logs.filter(
        log => log.statusCode >= 200 && log.statusCode < 400
    ).length;

    const failedRequests = logs.filter(
        log => log.statusCode >= 400
    ).length;

    const successRate = totalRequests > 0
        ? ((successfulRequests / totalRequests) * 100).toFixed(2)
        : "0.00";

    document.getElementById("totalRequests").textContent = totalRequests;
    document.getElementById("successRequests").textContent = successfulRequests;
    document.getElementById("failedRequests").textContent = failedRequests;
    document.getElementById("successRate").textContent = successRate + "%";


    // 2. RESPONSE TIME STATISTICS

    const responseTimes = logs.map(log => Number(log.responseTime));

    const averageTime = responseTimes.length > 0
        ? (responseTimes.reduce((a, b) => a + b, 0) / responseTimes.length).toFixed(2)
        : 0;

    const fastestTime = responseTimes.length > 0
        ? Math.min(...responseTimes)
        : 0;

    const slowestTime = responseTimes.length > 0
        ? Math.max(...responseTimes)
        : 0;

    document.getElementById("averageTime").textContent = averageTime + " ms";
    document.getElementById("fastestTime").textContent = fastestTime + " ms";
    document.getElementById("slowestTime").textContent = slowestTime + " ms";


    // 3. API REQUEST HISTORY

    const requestTable = document.getElementById("requestTable");

    requestTable.innerHTML = "";

    logs.forEach(log => {

        const row = document.createElement("tr");

        const values = [
            log.timestamp,
            log.method,
            log.endpoint,
            log.statusCode,
            log.responseTime + " ms"
        ];

        values.forEach(value => {

            const cell = document.createElement("td");
            cell.textContent = value;
            row.appendChild(cell);

        });

        requestTable.appendChild(row);

    });


    // 4. HTTP STATUS CODE ANALYSIS

    const statusCounts = {};

    logs.forEach(log => {

        const code = log.statusCode;

        statusCounts[code] = (statusCounts[code] || 0) + 1;

    });

    const statusTable = document.getElementById("statusTable");

    statusTable.innerHTML = "";

    Object.keys(statusCounts)
        .sort((a, b) => Number(a) - Number(b))
        .forEach(code => {

            let category;

            if (code >= 200 && code < 300) {
                category = "Success";
            }
            else if (code >= 300 && code < 400) {
                category = "Redirection";
            }
            else if (code >= 400 && code < 500) {
                category = "Client Error";
            }
            else if (code >= 500) {
                category = "Server Error";
            }
            else {
                category = "Other";
            }

            const row = document.createElement("tr");

            [code, category, statusCounts[code]].forEach(value => {

                const cell = document.createElement("td");
                cell.textContent = value;
                row.appendChild(cell);

            });

            statusTable.appendChild(row);

        });


    // 5. GROUP REQUESTS BY ENDPOINT

    const endpointStats = {};

    logs.forEach(log => {

        const endpoint = log.endpoint;

        if (!endpointStats[endpoint]) {

            endpointStats[endpoint] = {
                totalRequests: 0,
                failedRequests: 0,
                totalResponseTime: 0
            };

        }

        const stats = endpointStats[endpoint];

        stats.totalRequests++;

        if (log.statusCode >= 400) {
            stats.failedRequests++;
        }

        stats.totalResponseTime += Number(log.responseTime);

    });


    // 6. API FAILURE ANALYSIS

    const failureTable = document.getElementById("failureTable");

    failureTable.innerHTML = "";

    Object.entries(endpointStats).forEach(([endpoint, stats]) => {

        let status;

        if (stats.failedRequests === 0) {
            status = "Healthy";
        }
        else if (stats.failedRequests / stats.totalRequests >= 0.5) {
            status = "Critical";
        }
        else {
            status = "Issues";
        }

        const row = document.createElement("tr");

        [
            endpoint,
            stats.totalRequests,
            stats.failedRequests,
            status
        ].forEach(value => {

            const cell = document.createElement("td");
            cell.textContent = value;
            row.appendChild(cell);

        });

        failureTable.appendChild(row);

    });


    // 7. ENDPOINT RESPONSE TIME ANALYSIS

    const responseTimeTable =
        document.getElementById("responseTimeTable");

    responseTimeTable.innerHTML = "";

    Object.entries(endpointStats).forEach(([endpoint, stats]) => {

        const averageResponseTime =
            (stats.totalResponseTime / stats.totalRequests).toFixed(2);

        const row = document.createElement("tr");

        const endpointCell = document.createElement("td");
        endpointCell.textContent = endpoint;

        const timeCell = document.createElement("td");
        timeCell.textContent = averageResponseTime + " ms";

        row.appendChild(endpointCell);
        row.appendChild(timeCell);

        responseTimeTable.appendChild(row);

    });

}


// LOAD DASHBOARD ONCE

loadDashboard();