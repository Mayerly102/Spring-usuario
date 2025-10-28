package com.proyecto.api.Entity;

import java.io.Serializable;

import jakarta.persistence.*;

@Entity
@Table(name ="cliente")

public class Cliente implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
	@Column(name = "Id_cliente")
	private Integer idCliente;
	 
	@Column(name = "Nombre_cliente")
	private String nombreCliente;
		
	@Column(name = "Apellido_cliente")
	private String apellidoCliente;
		
	@Column(name = "Celular_cliente")
	private Long celularCliente;
		
	@Column(name = "Correo_cliente")
	private String correoCliente;

	public Integer getIdCliente() {
		return idCliente;
	}

	public void setIdCliente(Integer idCliente) {
		this.idCliente = idCliente;
	}

	public String getNombreCliente() {
		return nombreCliente;
	}

	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}

	public String getApellidoCliente() {
		return apellidoCliente;
	}

	public void setApellidoCliente(String apellidoCliente) {
		this.apellidoCliente = apellidoCliente;
	}

	public Long getCelularCliente() {
		return celularCliente;
	}

	public void setCelularCliente(Long celularCliente) {
		this.celularCliente = celularCliente;
	}

	public String getCorreoCliente() {
		return correoCliente;
	}

	public void setCorreoCliente(String correoCliente) {
		this.correoCliente = correoCliente;
	}
	
	
	

}
