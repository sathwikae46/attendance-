import { Component, OnInit } from '@angular/core';
import { StudentService } from './services/student.service';

@Component({
  selector: 'app-root',
  template: `
    <h1>QR Attendance System</h1>
    <button (click)="loadStudents()">Load Students</button>

    <ul>
      <li *ngFor="let s of students">{{ s.name }} - {{ s.email }}</li>
    </ul>
  `
})
export class AppComponent implements OnInit {
  students: any[] = [];

  constructor(private studentService: StudentService) {}

  ngOnInit() {}

  loadStudents() {
    this.studentService.getStudents().subscribe(data => {
      this.students = data;
    });
  }
}
