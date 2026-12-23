import { ComponentFixture, TestBed } from '@angular/core/testing';

import { TeacherSampleComponent } from '../app/educonnect/components/teachersample/teachersample.component';

describe('Day 25 - Angular Pipes Test Suite', () => {

  let fixture: ComponentFixture<TeacherSampleComponent>;
  let component: TeacherSampleComponent;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [TeacherSampleComponent]
    }).compileComponents();

    fixture = TestBed.createComponent(TeacherSampleComponent);
    component = fixture.componentInstance;

    fixture.detectChanges();
  });

  // Test 1: Verify number pipe
  it('should display teacher ID and experience using number pipe', () => {
    const element: HTMLElement = fixture.nativeElement;

    expect(element.textContent).toContain('Teacher ID:');
    expect(element.textContent).toContain('1');

    expect(element.textContent).toContain('Years of Experience:');
    expect(element.textContent).toContain('15');
  });

  // Test 2: Verify titlecase pipe
  it('should display teacher name using titlecase pipe', () => {
    component.teacher.fullName = 'jane smith';

    fixture.detectChanges();

    const element: HTMLElement = fixture.nativeElement;

    expect(element.textContent).toContain('Jane Smith');
  });

  // Test 3: Verify uppercase pipe
  it('should display subject using uppercase pipe', () => {
    component.teacher.subject = 'english';

    fixture.detectChanges();

    const element: HTMLElement = fixture.nativeElement;

    expect(element.textContent).toContain('ENGLISH');
  });

  // Test 4: Verify lowercase pipe
  it('should display email using lowercase pipe', () => {
    component.teacher.email = 'JANE@EXAMPLE.COM';

    fixture.detectChanges();

    const element: HTMLElement = fixture.nativeElement;

    expect(element.textContent).toContain('jane@example.com');
  });

  // Test 5: Verify button event binding
  it('should call logTeacherAttributes when button is clicked', () => {
    spyOn(component, 'logTeacherAttributes');

    const button: HTMLButtonElement =
      fixture.nativeElement.querySelector('button');

    button.click();

    expect(component.logTeacherAttributes).toHaveBeenCalled();
  });

});