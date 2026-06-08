# Proyecto de Equipo de Fútbol

## ¿Para qué sirve?
Este proyecto permite registrar los entrenamientos semanales de un equipo de fútbol 5 y determinar automáticamente los 5 jugadores titulares según su rendimiento.

## ¿Cómo ejecutarlo?
1. Tener MySQL
2. Crear la base de datos: `CREATE DATABASE futbol_db;`
3. Abrir el proyecto en VS Code
4. Ejecutar la clase `FutbolApplication.java` o con la extensión de Springboot
5. El proyecto corre en el puerto: `http://localhost:8080`

## Los Endpoints disponibles son

### Guardar entrenamiento
- Método: POST
- URL: http://localhost:8080/entrenamientos/guardar
- Body (JSON):
{
  "numeroEntrenamiento": 1,
  "jugadores": [
    { "nombre": "Jugador1", "potenciaTiro": 10, "velocidad": 5, "pasesEfectivos": 25 },
    { "nombre": "Jugador2", "potenciaTiro": 16, "velocidad": 5, "pasesEfectivos": 20 },
    { "nombre": "Jugador3", "potenciaTiro": 15, "velocidad": 3, "pasesEfectivos": 30 },
    { "nombre": "Jugador4", "potenciaTiro": 12, "velocidad": 4, "pasesEfectivos": 18 },
    { "nombre": "Jugador5", "potenciaTiro": 11, "velocidad": 3, "pasesEfectivos": 19 },
    { "nombre": "Jugador6", "potenciaTiro": 9,  "velocidad": 3, "pasesEfectivos": 22 },
    { "nombre": "Jugador7", "potenciaTiro": 10, "velocidad": 2, "pasesEfectivos": 24 }
  ]
}

### Ver equipo titular
- Método: GET
- URL: http://localhost:8080/entrenamientos/titulares
- Cabe aclarar que este no necesita un body