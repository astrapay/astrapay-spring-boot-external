import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { NotesFormComponent } from './components/notes-form/notes-form.component';
import { NotesListComponent } from './components/notes-list/notes-list.component';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, NotesFormComponent, NotesListComponent],
  templateUrl: './app.component.html',
  styleUrls: ['./app.module.css']
})
export class AppComponent {}
