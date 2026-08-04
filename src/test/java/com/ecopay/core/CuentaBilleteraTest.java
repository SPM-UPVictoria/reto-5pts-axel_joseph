package com.ecopay.core;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class CuentaBilleteraTest {

    // 1. Crear cuenta correctamente
    @Test
    public void deberiaCrearCuentaCorrectamente() throws Exception {

        CuentaBilletera cuenta =
                new CuentaBilletera("ACC-01", "Luffy Perez", 500, 100);

        assertEquals(500.0, cuenta.getSaldo(), 0.01);
        assertEquals(100, cuenta.getPuntosLealtad());
    }

    // 2. No permitir saldo inicial negativo
    @Test(expected = TransaccionInvalidaException.class)
    public void deberiaRechazarSaldoInicialNegativo() throws Exception {

        new CuentaBilletera("ACC-01", "Luffy Perez", -100, 0);

    }

    // 3. Depositar correctamente
    @Test
    public void deberiaDepositarCorrectamente() throws Exception {

        CuentaBilletera cuenta =
                new CuentaBilletera("ACC-01", "Luffy Perez", 500, 0);

        cuenta.depositar(200);

        assertEquals(700.0, cuenta.getSaldo(), 0.01);

    }

    // 4. No permitir depósito inválido
    @Test(expected = TransaccionInvalidaException.class)
    public void deberiaRechazarDepositoInvalido() throws Exception {

        CuentaBilletera cuenta =
                new CuentaBilletera("ACC-01", "Luffy Perez", 500, 0);

        cuenta.depositar(0);

    }

    // 5. Retirar correctamente
    @Test
    public void deberiaRetirarCorrectamente() throws Exception {

        CuentaBilletera cuenta =
                new CuentaBilletera("ACC-01", "Luffy Perez", 500, 0);

        cuenta.retirar(200);

        assertEquals(300.0, cuenta.getSaldo(), 0.01);

    }

    // 6. No permitir retirar más del saldo
    @Test(expected = TransaccionInvalidaException.class)
    public void deberiaRechazarRetiroPorSaldoInsuficiente() throws Exception {

        CuentaBilletera cuenta =
                new CuentaBilletera("ACC-01", "Luffy Perez", 500, 0);

        cuenta.retirar(600);

    }

    // 7. Compra normal (sin bono VIP)
    @Test
    public void deberiaRealizarCompraSinBonoVIP() throws Exception {

        CuentaBilletera cuenta =
                new CuentaBilletera("ACC-01", "Luffy Perez", 1000, 0);

        cuenta.realizarCompra(500);

        assertEquals(500.0, cuenta.getSaldo(), 0.01);
        assertEquals(50, cuenta.getPuntosLealtad());

    }

    // 8. Compra con bono VIP
    @Test
    public void deberiaOtorgarBonoVIP() throws Exception {

        CuentaBilletera cuenta =
                new CuentaBilletera("ACC-01", "Luffy Perez", 2000, 0);

        cuenta.realizarCompra(1000);

        assertEquals(1000.0, cuenta.getSaldo(), 0.01);
        assertEquals(150, cuenta.getPuntosLealtad());

    }

    // 9. Transferencia correcta
    @Test
    public void deberiaTransferirCorrectamente() throws Exception {

        CuentaBilletera origen =
                new CuentaBilletera("ACC-01", "Luffy", 1000, 0);

        CuentaBilletera destino =
                new CuentaBilletera("ACC-02", "Zoro", 500, 0);

        origen.transferir(destino, 300);

        assertEquals(700.0, origen.getSaldo(), 0.01);
        assertEquals(800.0, destino.getSaldo(), 0.01);

    }

    // 10. Transferencia con saldo insuficiente
    @Test(expected = TransaccionInvalidaException.class)
    public void deberiaRechazarTransferenciaPorSaldoInsuficiente() throws Exception {

        CuentaBilletera origen =
                new CuentaBilletera("ACC-01", "Luffy", 100, 0);

        CuentaBilletera destino =
                new CuentaBilletera("ACC-02", "Zoro", 500, 0);

        origen.transferir(destino, 300);

    }

    // 11. Canjear puntos correctamente
    @Test
    public void deberiaCanjearPuntosCorrectamente() throws Exception {

        CuentaBilletera cuenta =
                new CuentaBilletera("ACC-01", "Luffy", 100, 100);

        cuenta.canjearPuntosPorSaldo(50);

        assertEquals(105.0, cuenta.getSaldo(), 0.01);
        assertEquals(50, cuenta.getPuntosLealtad());

    }

    // 12. Rechazar canje inválido
    @Test(expected = TransaccionInvalidaException.class)
    public void deberiaRechazarCanjeNoMultiploDeDiez() throws Exception {

        CuentaBilletera cuenta =
                new CuentaBilletera("ACC-01", "Luffy", 100, 100);

        cuenta.canjearPuntosPorSaldo(55);

    }

}