### GUIA DE DISEÑO
# 1. ¿Qué hilos hay y cuántos de cada tipo? ¿Quién los crea y quién espera a quién?
   Vamos a tener 3 hilos, Pizzero, Bocatero y Cliente. Serían 2 + N hilos. Los crea la clase Restaurante y los clientes esperan a los cocineros.

# 2. ¿Qué variables comparten varios hilos? Para cada una: quién la lee y quién la modifica.
   Las variables pizzasDisponibles, bocadillosDisponibles, pizzasVendidas, bocadillosVendidos, dineroRecaudado, restauranteAbierto y clientesRestantes.
# 3. ¿Cuántos semáforos necesitáis, con qué valor inicial, y qué protege cada uno?
   Necesitariamos 1 semaforos para clientes, el valor inicial a 1 de todos.


# 4. Escribid el run() del cliente en pseudocódigo y marcad dónde va cada acquire() y cada release() 



# 5. El cliente al que le faltan productos espera 10 segundos. ¿Lo hace antes o después de soltar elmostrador? ¿Qué pasaría en el otro caso?
   Lo hace antes de soltar el mostrador, en el otro caso bloquearía impidiendo que los otros hilos puedan trabajar.


# 6. ¿Cómo se entera el pizzero de que el restaurante ha cerrado? ¿Cuándo y quién lo cierra?
   El restaurante se cierra cuando todos los clientes han comprado y se han ido y por ende los cocineros dejan de cocinar.