package com.example.clima;

import com.example.clima.dto.ClimaResponseDTO;
import com.example.clima.dto.WeatherDTO;
import com.example.clima.model.BusquedaClima;
import com.example.clima.service.BusquedaService;
import com.example.clima.service.ClimaApiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class ClimaApplication implements CommandLineRunner {
	@Autowired
	private ClimaApiService service;

	@Autowired
	private BusquedaService busquedaService;

	public static void main(String[] args) {
		SpringApplication.run(ClimaApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Scanner teclado = new Scanner(System.in);
		int opc = -1;
		do {

			System.out.println("=== CONSULTA DE CLIMA ===");
			System.out.println("""
					1. Consultar clima de una ciudad
					2. Ver historial completo
					3. Ver historial de una ciudad
					0. Salir
					""");
			opc = Integer.parseInt(teclado.nextLine());

			switch (opc){
				case 1 -> consultarClima(teclado);
				case 2 -> verHistorial();
				case 3 -> verHistorialCiudad(teclado);
				case 0 -> System.out.println("Nos vemos!");
				default -> System.out.println("Opcion no valida");

			}
		}while (opc!=0);

	}

	private void consultarClima(Scanner teclado){
		System.out.println("Ingrese la ciudad de la que desea conocer el clima: ");
		var ciudadDeseada = teclado.nextLine();
		ClimaResponseDTO respuesta = service.consultarClima(ciudadDeseada);

		if (respuesta.getWeather().isEmpty() || respuesta.getWeather() == null){
			System.out.println("No se encontraron datos");
			return;
		}

		System.out.println("DATOS ENCONTRADOS");
		String nombreCiudad = respuesta.getName();
		Double temperatura = respuesta.getMain().getTemp();
		Integer humedad = respuesta.getMain().getHumidity();
		String descripcion = respuesta.getWeather().getFirst().getDescription();

		System.out.println("CLIMA EN: " + nombreCiudad.toUpperCase());
		System.out.println("TEMPERATURA: " + temperatura + "C");
		System.out.println("HUMEDAD: " + humedad + "%");
		System.out.println("DESCRIPCION: " + descripcion);

		busquedaService.guardarBusqueda(respuesta);
		}

		private void verHistorial(){
			List<BusquedaClima> lista = busquedaService.listarHitorial();
			lista.forEach(busquedaClima -> {
				System.out.println("CLIMA EN: " + busquedaClima.getCiudad().toUpperCase());
				System.out.println("TEMPERATURA: " + busquedaClima.getTemperatura() + "C");
				System.out.println("HUMEDAD: " + busquedaClima.getHumedad() + "%");
				System.out.println("DESCRIPCION: " + busquedaClima.getDescripcion());
				System.out.println("===========================");
			});
		}

		private void verHistorialCiudad(Scanner teclado){

			System.out.println("Ingrese la ciudad d ela que desea conocer el historial");
			var ciudadDeseada = teclado.nextLine();
			System.out.println("HISTORIAL DE " + ciudadDeseada.toUpperCase());
			List<BusquedaClima> list = busquedaService.buscarPorCiudad(ciudadDeseada);
			list.forEach(busquedaClima -> {
				System.out.println("TEMPERATURA: " + busquedaClima.getTemperatura() + "C");
				System.out.println("HUMEDAD: " + busquedaClima.getHumedad() + "%");
				System.out.println("DESCRIPCION: " + busquedaClima.getDescripcion());
				System.out.println("===========================");
			});

		}

	}

