# TercerLote
# Nombre: Jasso Jiménez Sergio Itan
# Numero de cuenta: 324316348
Tercer Lote de ejercicios

169. Majority Element
El codigo usa dos variables un contador que empieza en 0 y mayor que empieza en 0. Recorre el arreglo con i, si contador == 0, toma el elemento actual como candidato con mayor = nums[i]. Luego, si mayor == nums[i] incrementa el contador, y si no, lo decrementa. La idea es que cada vez que aparece un valor distinto al candidato se  elimina uno del contador, y como el elemento mayoritario aparece más de la mitad de las veces, al final sobrevive como mayor. Devuelve mayor.

171. Excel Sheet Column Number
El codigo recorre columnTitle con un índice i, y en cada posición toma la letra con columnTitle.charAt(i). Calcula su valor con letra - 'A' + 1, que da 1 para 'A', 2 para 'B', y así hasta 26 para 'Z'. Luego actualiza total = 26 * total + valor, que va acumulando el resultado como si fuera un número en base 26, desplazando lo que ya tenías una posición a la izquierda y sumando el nuevo dígito. Al final devuelve total.
La expresión - 'A' + 1 se usa para convertir una letra mayúscula (char) en su posición numérica dentro del alfabeto, esto funciona por los valores numericos ascii.

190. Reverse Bits
El codigo usa resultado que empieza en 0 y un for de 32 iteraciones, una por cada bit. En cada paso saca el bit menos significativo de n con n & 1, lo guarda en bit, y lo agrega al resultado con resultado = resultado * 2 + bit, que equivale a desplazar resultado a la izquierda y poner el bit al final. Luego desplaza n a la derecha sin signo con n = n >>> 1 para revisar el siguiente bit. Al terminar las 32 iteraciones, resultado contiene los bits de n en orden invertido y lo devuelve.
n = n >>> 1 quita el ultimo digito y resultado = resultado * 2 + bit lo que hace es agregar un cero al fnal y colocar el nuevo digito.
     
192. Number of 1 Bits
El codigo usa un contador que empieza en 0 y un while que se repite mientras n > 0. En cada iteración revisa si el último bit es 1 con n % 2 == 1 y, si lo es, incrementa el contador. Luego divide n = n / 2 para desplazar los bits y revisar el siguiente. Cuando n llega a 0, ya revisó todos los bits y devuelve contador.
n%2 te da el ultimo digito y n/2 lo quita.
     
203. Remove Linked List Elements
El codigo crea un nodo auxiliar inicio con valor 0 cuyo next apunta a head, y una referencia actual que empieza en inicio. Este nodo auxiliar sirve para manejar sin problemas el caso en que la cabeza misma tenga que eliminarse. El while recorre mientras actual.next != null: si el valor del siguiente nodo es igual a val, lo salta con actual.next = actual.next.next sin avanzar actual, para volver a revisar el nuevo siguiente; si no coincide, avanza actual = actual.next. 
     
205. Isomorphic Strings
El codigo recorre s con un índice i y en cada posición busca la primera aparición del carácter de s en s con s.indexOf(s.charAt(i)) y la primera aparición del carácter de t en t con t.indexOf(t.charAt(i)). Si esas dos posiciones no coinciden, devuelve false, si todas coinciden a lo largo del recorrido, devuelve true. La idea es que dos caracteres que aparecen por primera vez en la misma posición en ambas cadenas mantienen la misma correspondencia.

207. Reverse Linked List
El codigo usa tres referencias, anterior que empieza en null, actual que empieza en head, y siguiente que se declara sin inicializar. Mientras actual no sea null, guarda el siguiente nodo con siguiente = actual.next, invierte el enlace con actual.next = anterior, avanza anterior = actual y mueve actual = siguiente para seguir con el resto de la lista. Cuando actual llega a null, anterior apunta a la que era la última posición de la lista original, que ahora es la nueva cabeza invertida, y eso devuelve. 
     
217. Contains Duplicate
El programa primero ordena el arreglo con Arrays.sort(nums), lo que deja los valores iguales juntos. Luego recorre con i desde 0 hasta nums.length - 2 comparando cada elemento con el siguiente: si nums[i] == nums[i + 1], encontró un duplicado y devuelve true. Si el ciclo termina sin encontrar ninguno, devuelve false.
Arrays.sort es un método estático de la clase java.util.Arrays que sirve para ordenar los elementos de un arreglo en orden ascendente lo utilice para que fuera mas facil encontrar los duplicados.

219. Contains Duplicate II
El código usa un HashMap llamado ultima que guarda para cada número la última posición donde apareció. Recorre nums con un índice i, si el número actual ya está en el mapa (ultima.containsKey(nums[i])) y la diferencia i - ultima.get(nums[i]) es menor o igual a k, devuelve true. En cualquier caso actualiza la posición del número en el mapa con ultima.put(nums[i], i), guardando siempre la aparición más reciente porque es la que da la distancia más corta para futuras comparaciones. Si termina el recorrido sin encontrar un par válido, devuelve false.
HasMap es una estructura de datos que guarda pares de clave y valor (clave -> valor) para buscar, insertar o actualizar datos. Es como un diccionario. Lo utilice para guardar las posiciones donde aparecen las letras y así comparar con la otra posición donde este la repetida.

228. Summary Ranges
el programa usa resultado para ir guardando los rangos y un índice i que empieza en 0. En cada iteración del while externo, j empieza en i y un while interno avanza j mientras el siguiente número sea exactamente nums[j] + 1, es decir, mientras el rango siga siendo consecutivo. Cuando el rango se corta, si i == j significa que fue un solo número y agrega nums[i] como string; si no, agrega el rango con el formato "inicio->fin" usando nums[i] y nums[j]. Luego salta al siguiente rango con i = j + 1 y repite. Al final devuelve la lista con todos los rangos resumidos.



