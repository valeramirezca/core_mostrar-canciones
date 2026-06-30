package com.valentina.controladores;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.valentina.modelos.Cancion;
import com.valentina.servicios.ServicioCanciones;

@Controller
public class ControladorCanciones {

	private ServicioCanciones servicio;

	public ControladorCanciones(ServicioCanciones servicio) {
		this.servicio = servicio;
	}

//	Mostrar canciones
	@GetMapping("/canciones")
	public String desplegarCanciones(Model model) {
		model.addAttribute("listaCanciones", servicio.obtenerTodasLasCanciones());
		return "canciones.jsp";
	}
// mostrar detalle de una canción
	@GetMapping("/canciones/detalle/{idCancion}")
	public String desplegarDetalleCancion(@PathVariable("idCancion") Long idCancion, Model model) {
		Cancion cancion = servicio.obtenerCancionPorId(idCancion);
		model.addAttribute("cancion", cancion);
		return "detalleCancion.jsp";
	}

}
