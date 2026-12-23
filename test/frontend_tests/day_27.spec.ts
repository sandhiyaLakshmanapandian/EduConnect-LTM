import { ComponentFixture, TestBed } from '@angular/core/testing';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';

import { StudentCreateComponent } from '../app/educonnect/components/studentcreate/studentcreate.component';
import { TeacherCreateComponent } from '../app/educonnect/components/teachercreate/teachercreate.component';
import { CourseCreateComponent } from '../app/educonnect/components/coursecreate/coursecreate.component';

describe('Day 27 - Angular Forms Test Suite', () => {

  let studentFixture: ComponentFixture<StudentCreateComponent>;
  let teacherFixture: ComponentFixture<TeacherCreateComponent>;
  let courseFixture: ComponentFixture<CourseCreateComponent>;

  let studentComponent: StudentCreateComponent;
  let teacherComponent: TeacherCreateComponent;
  let courseComponent: CourseCreateComponent;

  beforeEach(async () => {

    await TestBed.configureTestingModule({
      declarations: [
        StudentCreateComponent,
        TeacherCreateComponent,
        CourseCreateComponent
      ],
      imports: [
        CommonModule,
        FormsModule,
        ReactiveFormsModule
      ]
    }).compileComponents();

    studentFixture =
      TestBed.createComponent(StudentCreateComponent);

    teacherFixture =
      TestBed.createComponent(TeacherCreateComponent);

    courseFixture =
      TestBed.createComponent(CourseCreateComponent);

    studentComponent = studentFixture.componentInstance;
    teacherComponent = teacherFixture.componentInstance;
    courseComponent = courseFixture.componentInstance;

    studentFixture.detectChanges();
    teacherFixture.detectChanges();
    courseFixture.detectChanges();
  });


  // 1. Student Template-Driven Form
  it('should create Student with valid details using the form', () => {

    studentComponent.student.fullName = 'John Doe';
    studentComponent.student.email = 'john@example.com';

    studentComponent.onSubmit();

    expect(studentComponent.successMessage)
      .toBe('Student created successfully!');

    expect(studentComponent.errorMessage)
      .toBeNull();
  });


  // 2. Student Form Validation
  it('should show error message when required Student details are missing', () => {

    studentComponent.student.fullName = '';
    studentComponent.student.email = '';

    studentComponent.onSubmit();

    expect(studentComponent.errorMessage)
      .toBe('Please fill in all required fields.');

    expect(studentComponent.successMessage)
      .toBeNull();
  });


  // 3. Student Form Reset
  it('should reset Student form data', () => {

    studentComponent.student.fullName = 'John Doe';
    studentComponent.student.email = 'john@example.com';
    studentComponent.successMessage = 'Student created successfully!';

    studentComponent.resetForm();

    expect(studentComponent.student.fullName).toBe('');
    expect(studentComponent.student.email).toBe('');
    expect(studentComponent.successMessage).toBeNull();
    expect(studentComponent.errorMessage).toBeNull();
  });


  // 4. Teacher Reactive Form Validation
  it('should validate Teacher form fields', () => {

    const form = teacherComponent.teacherForm;

    form.setValue({
      teacherId: 1,
      fullName: 'Jane Smith',
      contactNumber: '9876543210',
      email: 'jane@example.com',
      subject: 'English',
      yearsOfExperience: 15
    });

    expect(form.valid).toBeTrue();
  });


  // 5. Teacher Invalid Contact Number
  it('should make Teacher form invalid for an incorrect contact number', () => {

    const form = teacherComponent.teacherForm;

    form.patchValue({
      teacherId: 1,
      fullName: 'Jane Smith',
      contactNumber: '12345',
      email: 'jane@example.com',
      subject: 'English',
      yearsOfExperience: 15
    });

    expect(form.get('contactNumber')?.invalid).toBeTrue();
    expect(form.valid).toBeFalse();
  });


  // 6. Teacher Submit
  it('should submit Teacher form when all fields are valid', () => {

    teacherComponent.teacherForm.setValue({
      teacherId: 1,
      fullName: 'Jane Smith',
      contactNumber: '9876543210',
      email: 'jane@example.com',
      subject: 'English',
      yearsOfExperience: 15
    });

    teacherComponent.onSubmit();

    expect(teacherComponent.successMessage)
      .toBe('Teacher created successfully!');

    expect(teacherComponent.errorMessage)
      .toBeNull();
  });


  // 7. Course Reactive Form Validation
  it('should validate Course form required fields', () => {

    const form = courseComponent.courseForm;

    form.setValue({
      courseId: 101,
      courseName: 'Java Full Stack',
      description: 'Java, Spring Boot and Angular',
      teacherId: 10
    });

    expect(form.valid).toBeTrue();
  });


  // 8. Course Submit and Reset
  it('should submit and reset Course form successfully', () => {

    courseComponent.courseForm.setValue({
      courseId: 101,
      courseName: 'Java Full Stack',
      description: 'Java, Spring Boot and Angular',
      teacherId: 10
    });

    courseComponent.onSubmit();

    expect(courseComponent.successMessage)
      .toBe('Course created successfully!');

    expect(courseComponent.errorMessage)
      .toBeNull();

    // Verify reset functionality
    courseComponent.resetForm();

    expect(courseComponent.courseForm.get('courseName')?.value)
      .toBeNull();

    expect(courseComponent.courseForm.get('teacherId')?.value)
      .toBeNull();
  });

});