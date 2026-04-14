# language: es
Característica: Compra E2E en Demoblaze
  Como usuario de la tienda Demoblaze
  Quiero comprar dos productos
  Para completar una compra exitosa

  Escenario: Comprar dos productos y finalizar la compra
    Dado que el usuario ingresa a la tienda Demoblaze
    Cuando agrega los productos al carrito
      | producto             |
      | Samsung galaxy s6    |
      | Nokia lumia 1520     |
    Y visualiza el carrito
    Y completa el formulario de compra con los datos
      | nombre        | pais     | ciudad   | tarjeta          | mes | anio |
      | Telmo Tester  | Colombia | Medellin | 4111111111111111 | 12  | 2028 |
    Entonces la compra debe finalizar exitosamente
