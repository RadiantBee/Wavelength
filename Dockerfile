FROM openjdk:18

COPY ./build/libs/Wavelength-0.0.1-SNAPSHOT.jar /app/

ENTRYPOINT java -jar /app/Wavelength-0.0.1-SNAPSHOT.jar

EXPOSE 8082
