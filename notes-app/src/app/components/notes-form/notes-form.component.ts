import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { NotesService } from '../../services/notes.service';

@Component({
  selector: 'app-notes-form',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './notes-form.component.html',
  styleUrls: ['./notes-form.component.css']
})
export class NotesFormComponent {
  content = '';
  isSubmitting = false;
  errorMsg = '';

  constructor(private notesSvc: NotesService) {}

  submit() {
    const trimmed = this.content.trim();
    if (!trimmed) {
      this.errorMsg = 'Content cannot be empty.';
      return;
    }
    this.errorMsg = '';
    this.isSubmitting = true;
    this.notesSvc.addNote(trimmed).subscribe({
      next: () => {
        this.content = '';
        this.isSubmitting = false;
        document.dispatchEvent(new CustomEvent('notes:refresh'));
      },
      error: (err) => {
        this.errorMsg = 'Unable to add note.';
        console.error(err);
        this.isSubmitting = false;
      }
    });
  }
}
