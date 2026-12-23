import { ComponentFixture, TestBed } from '@angular/core/testing';

import { StudentSampleComponent } from '../app/educonnect/components/studentsample/studentsample.component';
import { TeacherArrayComponent } from '../app/educonnect/components/teacherarray/teacherarray.component';
import { TeacherSampleComponent } from '../app/educonnect/components/teachersample/teachersample.component';

describe('Day 24 - Event Binding and Structural Directives Test Suite', () => {

  let studentFixture: ComponentFixture<StudentSampleComponent>;
  let teacherArrayFixture: ComponentFixture<TeacherArrayComponent>;
  let teacherFixture: ComponentFixture<TeacherSampleComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [
        StudentSampleComponent,
        TeacherArrayComponent,
        TeacherSampleComponent
      ]
    }).compileComponents();

    studentFixture = TestBed.createComponent(StudentSampleComponent);
    teacherArrayFixture = TestBed.createComponent(TeacherArrayComponent);
    teacherFixture = TestBed.createComponent(TeacherSampleComponent);

    studentFixture.detectChanges();
    teacherArrayFixture.detectChanges();
    teacherFixture.detectChanges();
  });

  // Test 1: Verify Student button invokes logStudentAttributes()
  it('should call logStudentAttributes when the button is clicked', () => {
    const component = studentFixture.componentInstance;

    spyOn(component, 'logStudentAttributes');

    const button: HTMLButtonElement =
      studentFixture.nativeElement.querySelector('button');

    button.click();

    expect(component.logStudentAttributes).toHaveBeenCalled();
  });

  // Test 2: Verify Teacher button invokes logTeacherAttributes()
  it('should call logTeacherAttributes when the button is clicked', () => {
    const component = teacherFixture.componentInstance;

    spyOn(component, 'logTeacherAttributes');

    const button: HTMLButtonElement =
      teacherFixture.nativeElement.querySelector('button');

    button.click();

    expect(component.logTeacherAttributes).toHaveBeenCalled();
  });

  // Test 3: Verify *ngFor displays all teachers
  it('should display all teachers using ngFor', () => {
    const element: HTMLElement = teacherArrayFixture.nativeElement;

    const teacherCards =
      element.querySelectorAll('.teacher-card');

    expect(teacherCards.length).toBe(3);

    expect(element.textContent).toContain('Jane Smith');
    expect(element.textContent).toContain('John Doe');
    expect(element.textContent).toContain('Alice Johnson');
  });

  // Test 4: Verify toggleDetails changes the display state
  it('should toggle teacher details when the button is clicked', () => {
    const component = teacherArrayFixture.componentInstance;

    expect(component.showDetails).toBeFalse();

    const button: HTMLButtonElement =
      teacherArrayFixture.nativeElement.querySelector('button');

    button.click();

    expect(component.showDetails).toBeTrue();

    button.click();

    expect(component.showDetails).toBeFalse();
  });

  // Test 5: Verify *ngIf displays message when teacher list is empty
  it('should display No teachers available when teachers array is empty', () => {
    const component = teacherArrayFixture.componentInstance;

    component.teachers = [];

    teacherArrayFixture.detectChanges();

    const element: HTMLElement =
      teacherArrayFixture.nativeElement;

    const noTeachers =
      element.querySelector('.no-teachers');

    expect(noTeachers).not.toBeNull();
    expect(element.textContent).toContain('No teachers available.');
  });

});