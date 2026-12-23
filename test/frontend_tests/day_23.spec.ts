import { ComponentFixture, TestBed } from '@angular/core/testing';

import { StudentSampleComponent } from '../app/educonnect/components/studentsample/studentsample.component';
import { TeacherSampleComponent } from '../app/educonnect/components/teachersample/teachersample.component';

describe('Day 23 - Sample Components Test Suite', () => {

  let studentFixture: ComponentFixture<StudentSampleComponent>;
  let teacherFixture: ComponentFixture<TeacherSampleComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [
        StudentSampleComponent,
        TeacherSampleComponent
      ]
    }).compileComponents();

    studentFixture = TestBed.createComponent(StudentSampleComponent);
    teacherFixture = TestBed.createComponent(TeacherSampleComponent);

    studentFixture.detectChanges();
    teacherFixture.detectChanges();
  });

  // Test 1: Verify StudentSampleComponent is created
  it('should create StudentSampleComponent', () => {
    const component = studentFixture.componentInstance;

    expect(component).toBeTruthy();
  });

  // Test 2: Verify student model data is initialized
  it('should initialize Student object with correct details', () => {
    const student = studentFixture.componentInstance.student;

    expect(student).toBeTruthy();
    expect(student.studentId).toBe(1);
    expect(student.fullName).toBe('John Doe');
    expect(student.contactNumber).toBe('1234567890');
    expect(student.email).toBe('john@example.com');
    expect(student.address).toBe('123 Main Street, Cityville');
  });

  // Test 3: Verify Student data is displayed in template
  it('should display Student details in the template', () => {
    const element: HTMLElement = studentFixture.nativeElement;

    expect(element.textContent).toContain('Student Details');
    expect(element.textContent).toContain('John Doe');
    expect(element.textContent).toContain('1234567890');
    expect(element.textContent).toContain('john@example.com');
    expect(element.textContent).toContain('123 Main Street, Cityville');
  });

  // Test 4: Verify Teacher model data is initialized
  it('should initialize Teacher object with correct details', () => {
    const teacher = teacherFixture.componentInstance.teacher;

    expect(teacher).toBeTruthy();
    expect(teacher.teacherId).toBe(1);
    expect(teacher.fullName).toBe('Jane Smith');
    expect(teacher.contactNumber).toBe('9876543210');
    expect(teacher.email).toBe('jane@example.com');
    expect(teacher.subject).toBe('English');
    expect(teacher.yearsOfExperience).toBe(15);
  });

  // Test 5: Verify Teacher data is displayed in template
  it('should display Teacher details in the template', () => {
    const element: HTMLElement = teacherFixture.nativeElement;

    expect(element.textContent).toContain('Teacher Details');
    expect(element.textContent).toContain('Jane Smith');
    expect(element.textContent).toContain('9876543210');
    expect(element.textContent).toContain('jane@example.com');
    expect(element.textContent).toContain('English');
    expect(element.textContent).toContain('15');
  });

});