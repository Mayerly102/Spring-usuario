import { Component } from '@angular/core';
import {NgClass } from '@angular/common';

@Component({
  selector: 'app-tecnologias',
  standalone: true,
  imports: [NgClass],
  templateUrl: './tecnologias.html',
  styleUrls: ['./tecnologias.css']
})
export class TecnologiasComponent {
  tecnologias = [
    { nombre: 'Angular', tipo: 'Frontend' },
    { nombre: 'Spring Boot', tipo: 'Backend' },
    { nombre: 'MongoDB', tipo: 'Base de Datos' }
  ];
}
