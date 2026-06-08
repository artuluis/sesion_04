<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login de Usuario - Ciberfarma</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-color: #f8f9fa;
        }
        .login-container {
            max-width: 400px;
            margin-top: 100px;
        }
    </style>
</head>
<body>

<div class="container d-flex justify-content-center">
    <div class="card login-container shadow-sm p-4 w-100">
        <div class="card-body">
            <h3 class="text-center mb-4 text-primary">Iniciar Sesión</h3>
            
            <form action="LoginServlet" method="POST">
                
                <div class="mb-3">
                    <label for="txtUsuario" class="form-label">Usuario o Correo</label>
                    <input type="text" class="form-control" id="txtUsuario" name="usuario" placeholder="Ej: U001" required>
                </div>
                
                <div class="mb-3">
                    <label for="txtClave" class="form-label">Contraseña</label>
                    <input type="password" class="form-control" id="txtClave" name="clave" placeholder="••••••••" required>
                </div>
                
                <div class="d-grid gap-2 mt-4">
                    <button type="submit" class="btn btn-primary">Ingresar</button>
                </div>
                
            </form>
            
        </div>
    </div>
</div>

</body>
</html>