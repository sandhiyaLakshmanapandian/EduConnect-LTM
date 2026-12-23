import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute, Router, convertToParamMap } from '@angular/router';
import { of } from 'rxjs';

import { TeacherSampleComponent } from '../app/educonnect/components/teachersample/teachersample.component';

describe('Day 26 - Angular Routing Test Suite', () => {

  let fixture: ComponentFixture<TeacherSampleComponent>;
  let component: TeacherSampleComponent;
  let routerSpy: jasmine.SpyObj<Router>;

  beforeEach(async () => {

    routerSpy = jasmine.createSpyObj('Router', ['navigate']);

    await TestBed.configureTestingModule({
      imports: [TeacherSampleComponent],
      providers: [
        {
          provide: ActivatedRoute,
          useValue: {
            paramMap: of(
              convertToParamMap({
                teacherId: '101'
              })
            ),
            queryParamMap: of(
              convertToParamMap({
                subject: 'English',
                page: '2'
              })
            )
          }
        },
        {
          provide: Router,
          useValue: routerSpy
        }
      ]
    }).compileComponents();

    fixture = TestBed.createComponent(TeacherSampleComponent);
    component = fixture.componentInstance;

    fixture.detectChanges();
  });


  it('should create the TeacherSampleComponent', () => {
    expect(component).toBeTruthy();
  });


  it('should read the teacherId from the route parameter', () => {

    expect(component.teacherId).toBe('101');
  });


  it('should read subject from the query parameter', () => {

    expect(component.subject).toBe('English');
  });


  it('should read page from the query parameter', () => {

    expect(component.page).toBe('2');
  });


  it('should display route parameter and query parameters in the template', () => {

    const compiled = fixture.nativeElement as HTMLElement;

    expect(compiled.textContent).toContain('101');
    expect(compiled.textContent).toContain('English');
    expect(compiled.textContent).toContain('2');
  });


  it('should navigate to teacher 2 with query parameters', () => {

    component.navigateToTeacher();

    expect(routerSpy.navigate).toHaveBeenCalledWith(
      ['/teacher', 2],
      {
        queryParams: {
          subject: 'Mathematics',
          page: 1
        }
      }
    );
  });


  it('should call navigate when Navigate to Teacher 2 button is clicked', () => {

    const buttons = fixture.nativeElement.querySelectorAll('button');

    const navigateButton = buttons[1];

    navigateButton.click();

    expect(routerSpy.navigate).toHaveBeenCalledWith(
      ['/teacher', 2],
      {
        queryParams: {
          subject: 'Mathematics',
          page: 1
        }
      }
    );
  });

});