import { Component } from '@angular/core';
import { DatePipe } from '@angular/common';
import { Student } from '../../models/Student';

@Component({
  selector: 'app-student-sample',
  standalone: true,
  imports: [DatePipe],
  templateUrl: './studentsample.component.html',
  styleUrls: ['./studentsample.component.scss']
})
export class StudentSampleComponent {

  student: Student = new Student(
    1,
    'John Doe',
    new Date('2000-01-01'),
    '1234567890',
    'john@example.com',
    '123 Main Street, Cityville'
  );


  logStudentAttributes():void{

    this.student.logAttributes();

  }

}