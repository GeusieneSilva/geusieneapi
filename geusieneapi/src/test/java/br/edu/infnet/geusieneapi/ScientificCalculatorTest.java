package br.edu.infnet.geusieneapi;

import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;


public class ScientificCalculatorTest {
	
	 private ScientificCalculator calculadora;
	 
	// Setup antes de cada teste
	 
	    @BeforeEach
	    
	    void inicializarCalculadora() {
	        calculadora = new ScientificCalculator();
	    }

	    //TESTES OPERAÇÕES BÁSICAS:
	
	  @Test 
 void deveSomar_QuandoNumeros_EntaoRetornarSomaCorreta() {
      
        //Dado - Given - Setup
         double numero1 = 5;
         double numero2 = 3;
         double resultadoEsperado = 8;
         
        //Quando - When - execution
        double resultadoAtual = calculadora.add(numero1, numero2);
        
        //Então - Then - assertion
        assertEquals(resultadoEsperado, resultadoAtual, "A soma de dois números não está correta.");
    }

	  @Test 
 void deveSubtrair_QuandoNumeros_EntaoRetornarSubtracaoCorreta() {

	        //Dado - Given - Setup
	         double numero1 = 5;
	         double numero2 = 3;
	         double resultadoEsperado = 2;
	         
	        //Quando - When - execution
	        double resultadoAtual = calculadora.subtract(numero1, numero2);
	        
	        //Então - Then - assertion
	        assertEquals(resultadoEsperado, resultadoAtual, "A subtração de dois números não está correta.");
	    }
	  
	  @Test 
 void deveCalcularRaizQuadrada_QuandoNumeros_EntaoRetornarRaizQuadradaCorreta() {

	        //Dado - Given - Setup
	         double numero = 4;
	         double resultadoEsperado = 2;
	         
	        //Quando - When - execution
	        double resultadoAtual = calculadora.squareRoot(numero);
	        
	        //Então - Then - assertion
	        assertEquals(resultadoEsperado, resultadoAtual, "A raiz quadrada de um número deve ser calculada corretamente.");
	    }
	  
	  // TESTE DE ERROS E EXCEÇÕES
	  
	  @Test 
 void deveLancarExcecao_QuandoNumeroNegativo_EntaoRetornarIllegalArgumentException() {

	        //Dado - Given - Setup
	         double numero = -4;
	        String mensagemEsperada = "Negative number";
	         
	        //Quando - When - execution
	        
	        IllegalArgumentException excecaoLancada = assertThrows(
	                IllegalArgumentException.class,
	                () -> calculadora.squareRoot(numero)
	            );
	        
	        //Então - Then - assertion
	        assertEquals(mensagemEsperada, excecaoLancada.getMessage (), "A mensagem da exception está incorreta!");
	    }
	  
	  @Test 
	  void deveLancarExcecao_QuandoDividirPorZero_EntaoRetornarIllegalArgumentException() {
	      //Dado - Given - Setup
		    double numerador = 10;
		    double denominador = 0;
		    String mensagemEsperada = "Division by zero";

		    // Quando - When - execution
		    IllegalArgumentException excecaoLancada = assertThrows(
		        IllegalArgumentException.class,
		        () -> calculadora.divide(numerador, denominador)
		    );

		    //Então - Then - assertion
		    assertEquals(mensagemEsperada, excecaoLancada.getMessage(),
		        "A mensagem da exceção está incorreta!");
		}
	  
	  // TESTES DE FUNÇÃO
	  
	  @Test
	  void deveCalcularLogaritmoNatural_QuandoNumeroPositivo_EntaoRetornarResultadoCorreto() {
		//Dado - Given - Setup
	      double numero = Math.E; // log(e) = 1
	      double resultadoEsperado = 1.0;

	      // Quando - When - execution
	      double resultadoAtual = calculadora.log(numero);

	      //Então - Then - assertion
	      assertEquals(resultadoEsperado, resultadoAtual, 0.0001, "O logaritmo natural não foi calculado corretamente.");
	  }

	  @Test
	  void deveCalcularSeno_QuandoGrauPositivo_EntaoRetornarResultadoCorreto() {
		//Dado - Given - Setup
	      double anguloGraus = 30.0;
	      double resultadoEsperado = 0.5; // sen(30°) = 0.5

	      // Quando - When - execution
	      double resultadoAtual = calculadora.sin(anguloGraus);

	      //Então - Then - assertion
	      assertEquals(resultadoEsperado, resultadoAtual, 0.0001, "O valor do seno não está correto.");
	  }
}
