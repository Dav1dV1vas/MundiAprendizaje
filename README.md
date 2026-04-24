# MundiAprendizaje (JavaFX + MVC + POO)

App de escritorio educativa para proyecto integrador:
- **Calculo**: ecuaciones de 1er grado y 2do grado
- **Ingles basico**: Verb To Be
- **Arquitectura**: MVC + Services + DAO
- **POO**: abstraccion, encapsulacion, herencia, polimorfismo
- **Persistencia**: SQLite (users + results)

## Abrir en Apache NetBeans
1) Instala **JDK 17**.
2) Abre NetBeans -> File -> Open Project y selecciona la carpeta `MundiAprendizaje`.
3) Espera a que Maven descargue dependencias.

## Ejecutar
### Opcion recomendada en NetBeans
- Clic derecho al proyecto -> **Run**.
- El archivo `nbactions.xml` ya esta configurado para que NetBeans use `javafx:run`.

### Si tu NetBeans sigue intentando usar `exec:exec`
- Clic derecho al proyecto -> **Custom** -> **Goals...**
- Escribe: `clean javafx:run`
- Ejecuta esos goals.

### Por consola
```bash
mvn clean javafx:run
```

## Estructura (MVC)
- `model/`  : entidades y ejercicios (POO)
- `view/`   : pantallas JavaFX (UI)
- `controller/` : control de eventos y flujo entre vistas
- `service/` : logica de negocio
- `dao/` : acceso a SQLite
- `util/` : validaciones, dialogos, hash

## Nota
Si usas JDK distinto de 17, puede haber problemas de compatibilidad con JavaFX.
