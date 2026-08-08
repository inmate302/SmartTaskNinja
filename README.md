# <img width="2600" height="729" alt="logo" src="https://github.com/user-attachments/assets/8390a22e-be8e-41ce-844d-f8920b86e99d" />
<img width="720" height="405" alt="SmartTaskNinja" src="https://github.com/user-attachments/assets/45e0fe50-138d-4318-a68a-c071265e4113" />

    # SmartTask NINJA

    Gestor de tareas para la linea de comandos.
    Permite crear tareas usando una descripcion y una id
    y asi poder marcarlas como completadas y/o eliminarlas.

    El foco de este proyecto fue hacer uso de los principios de
    Programacion Orientada a objetos tales como encapsulamiento,
    polimorfismo y herencia con el fin de crear un programa
    facil de mantener, facil de usar y con una buena experiencia 
    de usuario.

    ## Requisitos

    - JDK 15 o superior.
    - Acceso a la línea de comandos.

    ## Instalación

    1. Descarga el archivo .jar disponible en releases.
    2. Abre una terminal dentro de la carpeta del proyecto.
    3. Verifica si dispones de Java ejecutando los comandos:
 
    ```bash
        java -version
        javac -version

    ## Ejecución

    En tu linea de comandos de preferencia ejecuta el siguiente comando:
    ```bash
    java -jar SmartTaskNinja.jar

    ## Instrucciones de uso

    Cuando ejecutas el programa este solicita que crees una primera tarea
    indicando la descripción (no más de 21 carácteres) y su prioridad entre 1 y 3
    (dónde 3 establece la tarea como urgente). Posterior a crear esta primera tarea
    el programa nos presenta un menú con las siguientes opciones:
    
    <img width="1280" height="720" alt="screen1" src="https://github.com/user-attachments/assets/c36e8aae-a34b-4c18-b20b-db552bf86322" />
    
    1) Agregar una nueva tarea con prioridad entre 1 y 3.
    2) Marcar una tarea como realizada usando su id.
    3) Eliminar una tarea usando su id.
    x) Salir del programa.
    f) Rotar a través de los distintos filtros para las tareas (completadas, pendientes y todas las tareas).
    
    ## Pruebas
    
    ### Pre-requisitos
    - Librería JUnit 5:
       -[`junit-platform-console-standalone-6.1.2.jar`][https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/]
    
    Descarga el código fuente del proyecto haciendo click en "Download ZIP"
    o clónalo a un directorio usando este comando:
    
    ```bash
        git clone https://github.com/inmate302/SmartTaskNinja.git
    
    Una vez clonado o descargado el proyecto y con la librería Junit 5 en el directorio 'lib'
    desde el directorio raíz del proyecto debes compilar los tests y correrlos usando los siguientes comandos 
    en tu consola:
    
    ### Compilar Tests
    ```bash
        javac -cp "lib/*:src" -d bin src/tests/service/TaskManagerTest.java src/model/*.java src/service/*.java
        
    ### Ejecutar Tests
    ```bash
         java -jar lib/junit-platform-console-standalone-6.1.2.jar execute --class-path bin --scan-classpath
         
     Si usas vscode, la extensión 'Test Runner' viene incluída con el ¿Extension pack for java' lo cuál permite
     realizar las pruebas de manera fácil. Tan sólo tienes que abrir el proyecto en vscode dirigirte a al explorador
     de archivos, ir al directorio 'tests/services', haces click derecho en el archivo 'TaskManagerTest' y luego click
     en 'Run Tests'.
     
     <img width="562" height="542" alt="screen2" src="https://github.com/user-attachments/assets/1a04ccce-a218-4c75-bc06-ff037b9696f3" />
    
    ## Estructura del proyecto
    
    ```
SmartTaskNinja
└── src
    ├── contract
    │   └── Runnable.java
    ├── model
    │   ├── NormalTask.java
    │   ├── Task.java
    │   └── UrgentTask.java
    ├── service
    │   └── TaskManager.java
    ├── SmartTaskNinja.java
    ├── tests
    │   └── service
    │       └── TaskManagerTest.java
    └── view
        └── CliMenu.java
    ```
    
    
    
    
    ## Pensamientos y consideraciones posteriores
    
    Este proyecto nos permitió poner en práctica conceptos de POO, su diseño e intención fueron en pos 
    de hacerlo lo más modular posible y respetar el principio de responsabilidad única. Se toma la interfaz
    y se crea clase la clase Task que provee los atributos y los métodos para obtener y establecer dichos atributos, mientras sus clases hija NormalTask y UrgentTask entregan la cadena de texto correspondiente
    para indicar el tipo de tarea que son. La clase de gestor TaskManager proveelos  métodos para crear, buscar, marcar como completada y eliminar las tareas en arreglos o listas para posteriormente se impresos en pantalla en la clase
    Climenu que construye el menú y las interacciones con el usuario.
    
    Para evolucionar este proyecto en el futuro, se podría utilizar una librería como TamboUI o TUI4j para enriquecer
    la experiencia de usuario con una interfaz que actualice el estado en pantalla en tiempo real, uso de estilos y animaciones. Podría crearse una animación en el logo para darle la bienvenida al usuario en un primer uso o quizás
    dado el caracter de "Ninja" de la app, crear un resplandor en la terminal cada vez que se marca una tarea como completada. Estas adiciones por supuesto no darían ninguna funcionalidad al programa, pero si le darían más carácter
    y mejorarían la experiencia del usuario.
    
    Ahora en términos de funcionalidad si podríamos agregar tal vez un "modo mini", el cuál a diferencia del modo actual
    que es más interactivo este modo podría requerir de un parámetro. por ejemplo "-m", de manera que el programa se inicie
    e imprima inmediatamente sólo las tareas pendientes de manera reducida y utlizando menos espacio en pantalla. De esta manera el usuario podría incluir la ejecución de este programa con ese parametro en su archivo de configuración como .bashrc junto con neofetch o algún programa similar y tener la información impresa en pantalla cada vez que abra una terminal. Debemos de considerar que estas aplicaciones son atractivas para aquellas personas que viven en la terminal.
    
    ## Dato curioso no solicitado
    > La parte "Ninja" del nombre de esta app es en alusión al gestor de tareas TaskWarrior.

