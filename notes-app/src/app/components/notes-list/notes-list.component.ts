import { Component, OnDestroy, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { first } from 'rxjs';
import { Note } from '../../models/note.model';
import { NotesService } from '../../services/notes.service';

@Component({
  selector: 'app-notes-list',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './notes-list.component.html',
  styleUrls: ['./notes-list.component.css']
})
export class NotesListComponent implements OnInit, OnDestroy {
  notes: Note[] = [];
  loading = false;
  errorMsg = '';
  private refreshHandler = () => this.load();

  constructor(private notesSvc: NotesService) {}

  ngOnInit(): void {
    this.load();
    document.addEventListener('notes:refresh', this.refreshHandler);
  }

  ngOnDestroy(): void {
    document.removeEventListener('notes:refresh', this.refreshHandler);
  }

  load(): void {
    this.loading = true;
    this.errorMsg = '';
    this.notesSvc.getNotes().pipe(first()).subscribe({
      next: (data) => { this.notes = data; this.loading = false; },
      error: (err) => { this.errorMsg = 'Unable to load notes'; console.error(err); this.loading = false; }
    });
  }

  remove(id: number): void {
    if (!confirm('Do you want to delete this note?')) return;
    this.notesSvc.deleteNote(id).subscribe({
      next: () => this.load(),
      error: (err) => { this.errorMsg = 'Unable to delete note.'; console.error(err); }
    });
  }
}
