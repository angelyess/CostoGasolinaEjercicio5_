package com.mexiti.costogasolina
import junit.framework.TestCase.assertEquals
import org.junit.Test
import java.text.NumberFormat

class calcularMontoTest {

    @Test
    fun calcularMontoTest_20l_24_95(){
        //Prueba unitaria ejercicio 5

        val precio = 22.35 //Valor ejercicio 5
        val cantLitros = 40.0 //Valor ejercicio 5
        val darPropina = false
        val propina = 0.0

        val montoEsperado = NumberFormat.getCurrencyInstance().format(894.0)
        val montoActual = calcularMonto(precio,cantLitros,darPropina,propina)

        assertEquals(montoEsperado,montoActual)

    }

}
