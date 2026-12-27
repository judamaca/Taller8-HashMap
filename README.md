# Tabla hash en Java

Tabla hash hecha desde cero, sin usar `java.util.HashMap`. Es un taller de la materia Estructuras de Datos de la Universidad Industrial de Santander (UIS).

Guarda usuarios con id, nombre y email, y permite agregarlos, buscarlos, eliminarlos y mostrarlos.

## Cómo funciona

**Ubicar un usuario.** La función hash convierte el id en una posición de la tabla. Multiplica el código de cada carácter por un número primo según su lugar en el id, suma los resultados y toma el resto de dividir entre 11, que es el tamaño de la tabla.

Por ejemplo, para el id `A3`: 65 × 2 + 51 × 3 = 283, y 283 % 11 = **8**.

**Resolver colisiones.** La tabla tiene un tamaño fijo, pero la cantidad de ids posibles no tiene límite, así que dos ids distintos pueden caer en la misma posición. Eso es una colisión. Se resuelve con una lista enlazada simple en cada posición (encadenamiento):

```
posición 8:  [D1, Diego] -> [A3, Ana] -> null
```

**Encontrar un usuario.** Se calcula la posición con la misma función hash y se recorre solo la lista de esa posición, comparando cada id con `equals`.

Si se agrega un id que ya existe, el usuario nuevo reemplaza al anterior.

## Velocidad

| Caso | Buscar, agregar o eliminar |
|---|---|
| Promedio, con pocas colisiones | O(1) |
| Peor caso, todos en la misma posición | O(n) |

**Limitación:** la tabla tiene 11 posiciones y no crece. Con muchos usuarios, las listas se alargan y las operaciones se vuelven más lentas.

## Archivos

- `src/Usuario.java`: los datos de un usuario.
- `src/Node.java`: un nodo de la lista enlazada.
- `src/GestorHash.java`: la tabla hash y sus operaciones.
- `src/Main.java`: un ejemplo de uso.

## Cómo ejecutarlo

Necesitas tener instalado el JDK de Java.

```bash
git clone https://github.com/judamaca/Taller8-HashMap.git
cd Taller8-HashMap
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

## Ejemplo de salida

`Main` agrega tres usuarios, los busca, elimina a Ana y a Diego, y muestra los que quedan. Ana y Diego caen en la misma posición, y aun así se encuentra a cada uno:

```
Guardando a Ana (ID: A3) en el índice Hash: 8
Guardando a Diego (ID: D1) en el índice Hash: 8
Guardando a Zonia (ID: Z9) en el índice Hash: 10
Buscando A3: Usuario{id= 'A3', nombre= 'Ana', email= 'juan@email.com'}
Buscando D1: Usuario{id= 'D1', nombre= 'Diego', email= 'juan@email.com'}
Buscando Z9: Usuario{id= 'Z9', nombre= 'Zonia', email= 'juan@email.com'}
Buscando B6: null

--- LISTA DE USUARIOS EN TABLA HASH ---
Clave (ID): Z9 => Valor: Zonia
```
