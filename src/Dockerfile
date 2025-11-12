# 1. Usamos una imagen base oficial que ya tiene Java instalado
FROM eclipse-temurin:17-jdk

# 2. Copiamos el archivo fuente Java desde nuestro equipo al contenedor
COPY Calculadora.java .

# 3. Compilamos el archivo Java para generar el archivo .class
RUN javac Calculadora.java

# 4. Indicamos qué comando ejecutar al iniciar el contenedor
CMD ["java", "Calculadora"]
