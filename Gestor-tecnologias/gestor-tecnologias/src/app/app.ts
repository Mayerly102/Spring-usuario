import { Component, signal } from '@angular/core';
import { TecnologiasComponent } from './componentes/tecnologias/tecnologias';

@Component({
  selector: 'app-root',
  imports: [TecnologiasComponent],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  protected readonly title = signal('gestor-tecnologias');
}
