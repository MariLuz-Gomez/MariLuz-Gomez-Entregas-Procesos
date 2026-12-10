### GUIA DE DISEÑO
# 1. ¿Qué hilos hay y cuántos de cada tipo? ¿Quién los crea y quién espera a quién?
   Vamos a tener 3 hilos, Pizzero, Bocatero y Cliente. Serían 1 pizzero, 1 bocatero y N clientes. Los crea la clase Restaurante y los clientes esperan a los cocineros.

# 2. ¿Qué variables comparten varios hilos? Para cada una: quién la lee y quién la modifica.
   Las variables pizzasDisponibles, la lee y la modifica tanto pizzero como clientes; bocadillosDisponibles, la lee y la modifica tanto bocatero como clientes; pizzasVendidas, bocadillosVendidos, dineroRecaudado las lee tanto clientes como restaurante y las modifican los clientes; restauranteAbierto la leen los cocineros y la modifica el restaurante.
# 3. ¿Cuántos semáforos necesitáis, con qué valor inicial, y qué protege cada uno?
   Necesitariamos 3 semaforos, 1 por mostrador(1 pizzas, 1 bocatas) y otro para la caja, todos van a tener un valor inicial de 1.
# 4. Escribid el run() del cliente en pseudocódigo y marcad dónde va cada acquire() y cada release() 
INICIO run()

    Elegir aleatoriamente pizza o bocadillo
    Elegir aleatoriamente una cantidad entre 1 y 4
    Esperar 10 segundos

    cantidadRecogida = 0

    MIENTRAS cantidadRecogida sea menor que cantidadPedida

        SI quiere pizza

            semaforoPizzas.acquire()

            Coger las pizzas disponibles que necesite
            Restar las pizzas cogidas del mostrador
            Actualizar cantidadRecogida

            semaforoPizzas.release()

        SI NO

            semaforoBocadillos.acquire()

            Coger los bocadillos disponibles que necesite
            Restar los bocadillos cogidos del mostrador
            Actualizar cantidadRecogida

            semaforoBocadillos.release()

        FIN SI

        SI todavía le faltan productos

            Esperar 10 segundos

        FIN SI

    FIN MIENTRAS

    Calcular el precio total

    semaforoCaja.acquire()

    Actualizar la cantidad de productos vendidos
    Sumar el importe al dinero recaudado

    semaforoCaja.release()

    Mostrar cuánto ha pagado
    Despedirse del restaurante

FIN run()


# 5. El cliente al que le faltan productos espera 10 segundos. ¿Lo hace antes o después de soltar elmostrador? ¿Qué pasaría en el otro caso?
   El cliente debe esperar los 10 segundos después de liberar el semáforo del mostrador. Si esperase antes de liberarlo, impediría que el cocinero depositase nuevos productos y que otros clientes accediesen al mostrador.


# 6. ¿Cómo se entera el pizzero de que el restaurante ha cerrado? ¿Cuándo y quién lo cierra?
   El restaurante se cierra cuando todos los clientes han comprado y se han ido y por ende los cocineros dejan de cocinar. Es decir cuando el boolean "abierto" cambia a false el pizzero sabe que el restaurante ha cerrado.