<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Logistics Enterprise Application</title>
    <style>
        body { 
            font-family: Arial, sans-serif; 
            margin: 40px; 
            background-color: #f5f5f5; 
        }
        .container { 
            background-color: white; 
            padding: 20px; 
            border-radius: 8px; 
            box-shadow: 0 2px 4px rgba(0,0,0,0.1); 
        }
        h1 { 
            color: #333; 
        }
        .info { 
            background-color: #e7f3ff; 
            padding: 15px; 
            border-left: 4px solid #2196F3; 
            margin: 15px 0; 
        }
        .endpoints { 
            background-color: #f0f8f0; 
            padding: 15px; 
            border-left: 4px solid #4CAF50; 
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>${message}</h1>
        
        <div class="info">
            <strong>Versione:</strong> ${version}<br>
            <strong>Framework:</strong> Spring MVC<br>
            <strong>Java Version:</strong> 8<br>
            <strong>Ambiente:</strong> Enterprise
        </div>
        
        <div class="endpoints">
            <h3>Endpoint disponibili:</h3>
            <ul>
                <li><a href="/logistics-app/hello">/hello</a> - Hello World semplice</li>
                <li><a href="/logistics-app/status">/status</a> - Status dell'applicazione (JSON)</li>
            </ul>
        </div>
        
        <p><em>Applicazione pronta per lo sviluppo di funzionalità enterprise per automazione logistica.</em></p>
    </div>
</body>
</html>