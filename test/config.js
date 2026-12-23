const noOfDay = 32;

const testSuites = [
  {
    "day": 1,
    "dayWiseTestcase": [
      {
        "fileName": [
          "DayOneTest.java"
        ],
        "testcases": [
          {
            "name": "testCourseDefaultConstructorAndSetters",
            "value": "Verifies that the Course class supports the default constructor and that setter methods correctly assign values to the Course object's fields."
          },
          {
            "name": "testCourseParameterizedConstructor",
            "value": "Verifies that the parameterized constructor correctly initializes all Course object attributes with the supplied values."
          },
          {
            "name": "testCourseSettersUpdateValues",
            "value": "Verifies that the Course setter methods can update the existing values of the Course object's attributes."
          }
        ]
      }
    ]
  },
  {
    "day": 2,
    "dayWiseTestcase": [
      {
        "fileName": [
          "DayTwoTest.java"
        ],
        "testcases": [
          {
            "name": "testStudentParameterizedConstructor_Day2",
            "value": "Verifies that the Student parameterized constructor correctly initializes all Student attributes."
          },
          {
            "name": "testTeacherParameterizedConstructor_Day2",
            "value": "Verifies that the Teacher parameterized constructor correctly initializes all Teacher attributes."
          },
          {
            "name": "testStudentAndTeacherSettersAndGetters_Day2",
            "value": "Verifies that Student and Teacher classes provide working setter and getter methods for updating and retrieving object attributes."
          }
        ]
      }
    ]
  },
  {
    "day": 3,
    "dayWiseTestcase": [
      {
        "fileName": [
          "DayThreeTest.java"
        ],
        "testcases": [
          {
            "name": "testGetDatabaseConnection_Day3",
            "value": "Verifies that DatabaseConnectionManager establishes and returns a valid open database connection."
          }
        ]
      }
    ]
  },
  {
    "day": 4,
    "dayWiseTestcase": [
      {
        "fileName": [
          "DayFourTest.java"
        ],
        "testcases": [
          {
            "name": "testCourseServiceConstructorInjection_Day4",
            "value": "Verifies that CourseService accepts a CourseDAO implementation through constructor injection and stores the dependency correctly."
          },
          {
            "name": "testStudentServiceDelegatesToDAO_Day4",
            "value": "Verifies that StudentService delegates database operations to the injected StudentDAO implementation."
          },
          {
            "name": "testTeacherServiceDelegatesToDAO_Day4",
            "value": "Verifies that TeacherService delegates database operations to the injected TeacherDAO implementation."
          },
          {
            "name": "testAllJdbcServicesAcceptDAOImplementation_Day4",
            "value": "Verifies loose coupling by ensuring CourseService, StudentService, and TeacherService can work with custom DAO implementations supplied through dependency injection."
          }
        ]
      }
    ]
  },
  {
    "day": 5,
    "dayWiseTestcase": [
      {
        "fileName": [
          "DayFiveTest.java"
        ],
        "testcases": [
          {
            "name": "testStudentComparableByName_Day5",
            "value": "Verifies that Student implements the Comparable concept and compares Student objects based on fullName."
          },
          {
            "name": "testTeacherComparableByExperience_Day5",
            "value": "Verifies that Teacher implements the Comparable concept and compares Teacher objects based on yearsOfExperience."
          },
          {
            "name": "testStudentListSortedByName_Day5",
            "value": "Verifies that Student objects can be sorted according to their fullName using the Comparable implementation."
          },
          {
            "name": "testTeacherListSortedByExperience_Day5",
            "value": "Verifies that Teacher objects can be sorted according to their yearsOfExperience using the Comparable implementation."
          }
        ]
      }
    ]
  },
  {
    "day": 6,
    "dayWiseTestcase": [
      {
        "fileName": [
          "DaySixTest.java"
        ],
        "testcases": [
          {
            "name": "testAddAndGetCourse_Day6",
            "value": "Verifies that a Course can be inserted into the database and retrieved successfully using its course ID."
          },
          {
            "name": "testUpdateCourse_Day6",
            "value": "Verifies that an existing Course record can be updated and the modified values can be retrieved successfully."
          },
          {
            "name": "testDeleteCourse_Day6",
            "value": "Verifies that an existing Course record can be deleted from the database."
          },
          {
            "name": "testGetAllCoursesThroughService_Day6",
            "value": "Verifies that CourseService retrieves all Course records by delegating the operation to the CourseDAO."
          }
        ]
      }
    ]
  },
  {
    "day": 7,
    "dayWiseTestcase": [
      {
        "fileName": [
          "DaySevenTest.java"
        ],
        "testcases": [
          {
            "name": "testAddStudentAndGetStudentById_Day7",
            "value": "Verifies that a Student can be inserted into the database and retrieved successfully using the student ID."
          },
          {
            "name": "testUpdateStudent_Day7",
            "value": "Verifies that an existing Student record can be updated and the modified values are persisted correctly."
          },
          {
            "name": "testDeleteStudent_Day7",
            "value": "Verifies that an existing Student record can be deleted from the database."
          },
          {
            "name": "testGetAllStudents_Day7",
            "value": "Verifies that StudentService can retrieve all Student records through the StudentDAO."
          },
          {
            "name": "testGetAllStudentsSortedByNameThroughService_Day7",
            "value": "Verifies that StudentService retrieves Student records and sorts them by fullName using the Comparable implementation."
          }
        ]
      }
    ]
  },
  {
    "day": 8,
    "dayWiseTestcase": [
      {
        "fileName": [
          "DayEightTest.java"
        ],
        "testcases": [
          {
            "name": "testAddTeacherAndGetTeacherById_Day8",
            "value": "Verifies that a Teacher can be inserted into the database and retrieved successfully using the teacher ID."
          },
          {
            "name": "testUpdateTeacher_Day8",
            "value": "Verifies that an existing Teacher record can be updated and the modified values are persisted correctly."
          },
          {
            "name": "testDeleteTeacher_Day8",
            "value": "Verifies that an existing Teacher record can be deleted from the database."
          },
          {
            "name": "testGetAllTeachers_Day8",
            "value": "Verifies that TeacherService can retrieve all Teacher records through the TeacherDAO."
          },
          {
            "name": "testGetTeacherSortedByExperience_Day8",
            "value": "Verifies that TeacherService retrieves Teacher records and sorts them based on yearsOfExperience using the Comparable implementation."
          }
        ]
      }
    ]
  },
  {
    "day": 9,
    "dayWiseTestcase": [
      {
        "fileName": [
          "DayNineTest.java"
        ],
        "testcases": [
          {
            "name": "testSpringBootApplicationAnnotation_Day9",
            "value": "Verifies that the main application class is configured with the @SpringBootApplication annotation."
          }
        ]
      }
    ]
  },
  {
    "day": 10,
    "dayWiseTestcase": [
      {
        "fileName": [
          "DayTenTest.java"
        ],
        "testcases": [
          {
            "name": "testCourseControllerRestControllerAnnotation_Day10",
            "value": "Verifies that CourseController is configured as a REST controller using the @RestController annotation."
          },
          {
            "name": "testStudentControllerRestControllerAnnotation_Day10",
            "value": "Verifies that StudentController is configured as a REST controller using the @RestController annotation."
          },
          {
            "name": "testStudentComparableConcept_Day10",
            "value": "Verifies that the Student class implements the Comparable interface, demonstrating the required comparison concept."
          },
          {
            "name": "testStudentCompareToByFullName_Day10",
            "value": "Verifies that Student.compareTo() compares Student objects based on their fullName values."
          }
        ]
      }
    ]
  },
 {
    "day": 11,
    "dayWiseTestcase": [
      {
        "fileName": [
          "DayElevenTest.java"
        ],
        "testcases": [
          {
            "name": "testTeacherControllerRestController_Day11",
            "value": "Verifies that TeacherController is configured as a REST controller using the @RestController annotation."
          },
          {
            "name": "testCourseJpaEntityMapping_Day11",
            "value": "Verifies that Course is mapped as a JPA entity with @Entity and has a properly configured primary key using @Id and @GeneratedValue."
          },
          {
            "name": "testStudentJpaEntityMapping_Day11",
            "value": "Verifies that Student is mapped as a JPA entity with @Entity and has a properly configured primary key using @Id and @GeneratedValue."
          },
          {
            "name": "testStudentComparableByName_Day11",
            "value": "Verifies that Student implements Comparable and compares Student objects based on fullName."
          },
          {
            "name": "testTeacherComparableByExperience_Day11",
            "value": "Verifies that Teacher implements Comparable and compares Teacher objects based on yearsOfExperience."
          }
        ]
      }
    ]
  },
  {
    "day": 12,
    "dayWiseTestcase": [
      {
        "fileName": [
          "DayTwelveTest.java"
        ],
        "testcases": [
          {
            "name": "testAddStudentToArrayList_Day12",
            "value": "Verifies that Student objects can be added to and stored in an ArrayList."
          },
          {
            "name": "testGetAllStudentsSortedByNameFromArrayList_Day12",
            "value": "Verifies that students stored in an ArrayList can be retrieved and sorted by fullName using the required comparison concept."
          },
          {
            "name": "testGetAllStudent_Day12",
            "value": "Verifies that the service can retrieve all students maintained in the ArrayList."
          }
        ]
      }
    ]
  },
  {
    "day": 13,
    "dayWiseTestcase": [
      {
        "fileName": [
          "DayThirteenTest.java"
        ],
        "testcases": [
          {
            "name": "testGetAllStudent_Day13",
            "value": "Verifies that the Student REST controller successfully retrieves all students and returns the expected response."
          },
          {
            "name": "testGetAllStudentsSortedByName_Day13",
            "value": "Verifies that the Student service or controller retrieves students sorted by fullName."
          },
          {
            "name": "testUpdateStudentController_Day13",
            "value": "Verifies that the Student REST controller successfully updates an existing student and returns the updated result."
          },
          {
            "name": "testDeleteStudentController_Day13",
            "value": "Verifies that the Student REST controller successfully deletes an existing student."
          }
        ]
      }
    ]
  },
  {
    "day": 14,
    "dayWiseTestcase": [
      {
        "fileName": [
          "DayFourteenTest.java"
        ],
        "testcases": [
          {
            "name": "testAddTeacherController_Day14",
            "value": "Verifies that the Teacher REST controller successfully adds a new teacher and returns the expected response."
          },
          {
            "name": "testUpdateTeacherController_Day14",
            "value": "Verifies that the Teacher REST controller successfully updates an existing teacher."
          },
          {
            "name": "testDeleteTeacherController_Day14",
            "value": "Verifies that the Teacher REST controller successfully deletes an existing teacher."
          },
          {
            "name": "testGetAllTeacher_Day14",
            "value": "Verifies that the Teacher REST controller successfully retrieves all teachers."
          },
          {
            "name": "testGetTeacherById_Day14",
            "value": "Verifies that the Teacher REST controller successfully retrieves a teacher using the teacher ID."
          }
        ]
      }
    ]
  },
  {
    "day": 15,
    "dayWiseTestcase": [
      {
        "fileName": [
          "DayFifteenTest.java"
        ],
        "testcases": [
          {
            "name": "testGetAllCoursesController_Day15",
            "value": "Verifies that the Course REST controller successfully retrieves all courses."
          },
          {
            "name": "testUpdateCourse_Day15",
            "value": "Verifies that the Course REST controller successfully updates an existing course."
          },
          {
            "name": "testDeleteCourse_Day15",
            "value": "Verifies that the Course REST controller successfully deletes an existing course."
          }
        ]
      }
    ]
  },
  {
    "day": 16,
    "dayWiseTestcase": [
      {
        "fileName": [
          "DaySixteenTest.java"
        ],
        "testcases": [
          {
            "name": "testAddStudentThrowsStudentAlreadyExistsException_Day16",
            "value": "Verifies that attempting to add a student that already exists results in StudentAlreadyExistsException."
          },
          {
            "name": "testAddTeacherThrowsTeacherAlreadyExistsException_Day16",
            "value": "Verifies that attempting to add a teacher that already exists results in TeacherAlreadyExistsException."
          },
          {
            "name": "testCourseNotFoundException_Day16",
            "value": "Verifies that attempting to access or update a non-existing course results in CourseNotFoundException."
          },
          {
            "name": "testDoesNotThrowTeacherAlreadyExistsException_Day16",
            "value": "Verifies that adding a new teacher with a unique identifier does not incorrectly throw TeacherAlreadyExistsException."
          }
        ]
      }
    ]
  },
  {
    "day": 17,
    "dayWiseTestcase": [
      {
        "fileName": [
          "DaySeventeenTest.java"
        ],
        "testcases": [
          {
            "name": "testServiceGetAllEnrollments_Day17",
            "value": "Verifies that EnrollmentService successfully retrieves all enrollment records."
          },
          {
            "name": "testServiceGetEnrollmentById_Day17",
            "value": "Verifies that EnrollmentService successfully retrieves an enrollment using its enrollment ID."
          },
          {
            "name": "testControllerCreateEnrollment_Day17",
            "value": "Verifies that the Enrollment REST controller successfully creates a new enrollment and returns the expected response."
          }
        ]
      }
    ]
  },
  {
    "day": 18,
    "dayWiseTestcase": [
      {
        "fileName": [
          "DayEighteenTest.java"
        ],
        "testcases": [
          {
            "name": "testCreateAttendance_Day18",
            "value": "Verifies that AttendanceService successfully creates and stores a new attendance record."
          },
          {
            "name": "testGetAllAttendances_Day18",
            "value": "Verifies that AttendanceService successfully retrieves all attendance records."
          },
          {
            "name": "testGetAttendancesByStudentId_Day18",
            "value": "Verifies that attendance records can be retrieved for a specific student using the student ID."
          },
          {
            "name": "testDeleteAttendanceService_Day18",
            "value": "Verifies that AttendanceService successfully deletes an existing attendance record."
          }
        ]
      }
    ]
  },
  {
    "day": 19,
    "dayWiseTestcase": [
      {
        "fileName": [
          "DayNineteenTest.java"
        ],
        "testcases": [
          {
            "name": "testGenerateToken_Day19",
            "value": "Verifies that the authentication component successfully generates a security token for valid user credentials."
          },
          {
            "name": "testValidateToken_Day19",
            "value": "Verifies that a generated security token can be validated successfully."
          },
          {
            "name": "testGetStudent_Day19",
            "value": "Verifies that an authenticated request can successfully retrieve student information."
          },
          {
            "name": "testUnauthorisedAddTeacher_Day19",
            "value": "Verifies that an unauthenticated or unauthorized request to add a teacher is rejected."
          },
          {
            "name": "testTeacherControllerAddTeacher_Day19",
            "value": "Verifies that an authorized request can successfully add a new teacher through the TeacherController."
          },
          {
            "name": "testAddCourse_Day19",
            "value": "Verifies that an authorized request can successfully add a new course through the CourseController."
          }
        ]
      }
    ]
  },
  {
    "day": 20,
    "dayWiseTestcase": [
      {
        "fileName": [
          "DayTwentyTest.java"
        ],
        "testcases": [
          {
            "name": "testRegisterUser_Failure_Day20",
            "value": "Verifies that user registration correctly handles invalid or duplicate registration details and returns the expected failure response."
          },
          {
            "name": "testLoginUser_Success_Day20",
            "value": "Verifies that a registered user can successfully log in with valid credentials and receive the expected authentication response."
          },
          {
            "name": "testGetUserDetails_Success_Day20",
            "value": "Verifies that authenticated user details can be successfully retrieved for an existing user."
          },
          {
            "name": "testGetUserDetails_UserNotFound_Day20",
            "value": "Verifies that requesting details for a non-existing user is handled correctly with the expected user-not-found behavior."
          }
        ]
      }
    ]
  },
{
  day: 21,
  dayWiseTestcase: [
    {
      fileName: [
        "day_21.test.js"
      ],
      testcases: [
          {
            "name": "test login function should log correct information - Day 21",
            "value": "test login function should log correct information - Day 21"
          },
          {
            "name": "test register function should log correct information - Day 21",
            "value": "test register function should log correct information - Day 21"
          }
        ]
    }
  ]
},
 {
    "day": 22,
    "dayWiseTestcase": [
      {
        "fileName": [
          "day_22.spec.ts"
        ],
        "testcases": [
          {
            "name": "Model Classes Test Suite should create a Student object and log its attributes",
            "value": "Verifies that a Student model object can be created with the expected attributes and that logAttributes() logs the Student details correctly."
          },
          {
            "name": "Model Classes Test Suite should create a Teacher object and log its attributes",
            "value": "Verifies that a Teacher model object can be created with the expected attributes and that logAttributes() logs the Teacher details correctly."
          },
          {
            "name": "Model Classes Test Suite should create a Course object and log its attributes",
            "value": "Verifies that a Course model object can be created with the expected attributes and that logAttributes() logs the Course details correctly."
          },
          {
            "name": "Model Classes Test Suite should create an Enrollment object and log its attributes",
            "value": "Verifies that an Enrollment model object can be created with the expected attributes and that logAttributes() logs the Enrollment details correctly."
          }
        ]
      }
    ]
  },
  {
    "day": 23,
    "dayWiseTestcase": [
      {
        "fileName": [
          "day_23.spec.ts"
        ],
        "testcases": [
          {
            "name": "Day 23 - Sample Components Test Suite should create StudentSampleComponent",
            "value": "Verifies that the StudentSampleComponent is successfully created and initialized by Angular."
          },
          {
            "name": "Day 23 - Sample Components Test Suite should initialize Student object with correct details",
            "value": "Verifies that StudentSampleComponent initializes its Student model with the expected student details."
          },
          {
            "name": "Day 23 - Sample Components Test Suite should display Student details in the template",
            "value": "Verifies that Student model properties are displayed correctly in the component template using Angular interpolation."
          },
          {
            "name": "Day 23 - Sample Components Test Suite should initialize Teacher object with correct details",
            "value": "Verifies that TeacherSampleComponent initializes its Teacher model with the expected teacher details."
          },
          {
            "name": "Day 23 - Sample Components Test Suite should display Teacher details in the template",
            "value": "Verifies that Teacher model properties are displayed correctly in the component template using Angular interpolation."
          }
        ]
      }
    ]
  },
  {
    "day": 24,
    "dayWiseTestcase": [
      {
        "fileName": [
          "day_24.spec.ts"
        ],
        "testcases": [
          {
            "name": "Day 24 - Event Binding and Structural Directives Test Suite should call logStudentAttributes when the button is clicked",
            "value": "Verifies Angular event binding by ensuring that clicking the Student button invokes the logStudentAttributes() method."
          },
          {
            "name": "Day 24 - Event Binding and Structural Directives Test Suite should call logTeacherAttributes when the button is clicked",
            "value": "Verifies Angular event binding by ensuring that clicking the Teacher button invokes the logTeacherAttributes() method."
          },
          {
            "name": "Day 24 - Event Binding and Structural Directives Test Suite should display all teachers using ngFor",
            "value": "Verifies the use of the ngFor structural directive by checking that all Teacher objects in the teachers collection are rendered in the template."
          },
          {
            "name": "Day 24 - Event Binding and Structural Directives Test Suite should toggle teacher details when the button is clicked",
            "value": "Verifies event binding and component state change by ensuring that clicking the toggle button changes the showDetails value."
          },
          {
            "name": "Day 24 - Event Binding and Structural Directives Test Suite should display No teachers available when teachers array is empty",
            "value": "Verifies the ngIf structural directive by checking that the No teachers available message is displayed when the teachers collection is empty."
          }
        ]
      }
    ]
  },
  {
    "day": 25,
    "dayWiseTestcase": [
      {
        "fileName": [
          "day_25.spec.ts"
        ],
        "testcases": [
          {
            "name": "Day 25 - Angular Pipes Test Suite should display teacher ID and experience using number pipe",
            "value": "Verifies that Angular's number pipe formats the Teacher ID and years of experience correctly in the template."
          },
          {
            "name": "Day 25 - Angular Pipes Test Suite should display teacher name using titlecase pipe",
            "value": "Verifies that Angular's titlecase pipe converts the teacher's full name into title case when displayed."
          },
          {
            "name": "Day 25 - Angular Pipes Test Suite should display subject using uppercase pipe",
            "value": "Verifies that Angular's uppercase pipe converts the teacher's subject to uppercase when displayed."
          },
          {
            "name": "Day 25 - Angular Pipes Test Suite should display email using lowercase pipe",
            "value": "Verifies that Angular's lowercase pipe converts the teacher's email address to lowercase when displayed."
          },
          {
            "name": "Day 25 - Angular Pipes Test Suite should call logTeacherAttributes when button is clicked",
            "value": "Verifies Angular event binding by ensuring that clicking the button invokes logTeacherAttributes()."
          }
        ]
      }
    ]
  },
  {
    "day": 26,
    "dayWiseTestcase": [
      {
        "fileName": [
          "day_26.spec.ts"
        ],
        "testcases": [
          {
            "name": "Day 26 - Angular Routing Test Suite should create the TeacherSampleComponent",
            "value": "Verifies that the TeacherSampleComponent can be successfully created with its routing dependencies."
          },
          {
            "name": "Day 26 - Angular Routing Test Suite should read the teacherId from the route parameter",
            "value": "Verifies that the component reads and stores the teacherId value from the Angular route parameter."
          },
          {
            "name": "Day 26 - Angular Routing Test Suite should read subject from the query parameter",
            "value": "Verifies that the component reads and stores the subject value from the Angular query parameters."
          },
          {
            "name": "Day 26 - Angular Routing Test Suite should read page from the query parameter",
            "value": "Verifies that the component reads and stores the page value from the Angular query parameters."
          },
          {
            "name": "Day 26 - Angular Routing Test Suite should display route parameter and query parameters in the template",
            "value": "Verifies that route and query parameter values are displayed correctly in the component template."
          },
          {
            "name": "Day 26 - Angular Routing Test Suite should navigate to teacher 2 with query parameters",
            "value": "Verifies programmatic navigation by checking that the Router navigates to teacher 2 with subject and page query parameters."
          },
          {
            "name": "Day 26 - Angular Routing Test Suite should call navigate when Navigate to Teacher 2 button is clicked",
            "value": "Verifies event binding and programmatic routing by ensuring that clicking the navigation button triggers Router navigation with the expected parameters."
          }
        ]
      }
    ]
  },
  {
    "day": 27,
    "dayWiseTestcase": [
      {
        "fileName": [
          "day_27.spec.ts"
        ],
        "testcases": [
          {
            "name": "Day 27 - Angular Forms Test Suite should create Student with valid details using the form",
            "value": "Verifies that the Template-Driven Student form accepts valid required details and displays the successful submission message."
          },
          {
            "name": "Day 27 - Angular Forms Test Suite should show error message when required Student details are missing",
            "value": "Verifies Template-Driven form validation by checking that missing required Student details produce the expected error message."
          },
          {
            "name": "Day 27 - Angular Forms Test Suite should reset Student form data",
            "value": "Verifies that the Student reset functionality clears the model data and removes success and error messages."
          },
          {
            "name": "Day 27 - Angular Forms Test Suite should validate Teacher form fields",
            "value": "Verifies Reactive Forms by checking that valid Teacher form values satisfy the configured required, pattern, email, and minimum-value validators."
          },
          {
            "name": "Day 27 - Angular Forms Test Suite should make Teacher form invalid for an incorrect contact number",
            "value": "Verifies the Reactive Form pattern validator by ensuring that a contact number that is not exactly 10 digits makes the Teacher form invalid."
          },
          {
            "name": "Day 27 - Angular Forms Test Suite should submit Teacher form when all fields are valid",
            "value": "Verifies that a valid Teacher Reactive Form can be submitted successfully and displays the expected success message."
          },
          {
            "name": "Day 27 - Angular Forms Test Suite should validate Course form required fields",
            "value": "Verifies that the Course Reactive Form correctly validates its required fields and becomes valid when all required values are supplied."
          },
          {
            "name": "Day 27 - Angular Forms Test Suite should submit and reset Course form successfully",
            "value": "Verifies successful Course form submission and confirms that the reset functionality clears the form values."
          }
        ]
      }
    ]
  },
{
  day: 28,
  dayWiseTestcase: [
    {
      fileName: [
        "day_28.spec.ts"
      ],
      testcases: [
          {
            "name": "Auth Components Test Suite LoginComponent should create the login component",
            "value": "Auth Components Test Suite Login Component should create the login component"
          },
          {
            "name": "Auth Components Test Suite LoginComponent should initialize login form with empty fields",
            "value": "Auth Components Test Suite Login Component should initialize login form with empty fields"
          },
          {
            "name": "Auth Components Test Suite LoginComponent should validate username and password as required",
            "value": "Auth Components Test Suite Login Component should validate username and password as required"
          },
          {
            "name": "Auth Components Test Suite LoginComponent should display an error message if form is invalid on submit",
            "value": "Auth Components Test Suite Login Component should display an error message if form is invalid on submit"
          },
          {
            "name": "Auth Components Test Suite LoginComponent should display a success message on valid form submission",
            "value": "Auth Components Test Suite Login Component should display a success message on valid form submission"
          },
          {
            "name": "Auth Components Test Suite RegistrationComponent should create the registration component",
            "value": "Auth Components Test Suite Registration Component should create the registration component"
          },
          {
            "name": "Auth Components Test Suite RegistrationComponent should initialize registration form with empty fields",
            "value": "Auth Components Test Suite Registration Component should initialize registration form with empty fields"
          },
          {
            "name": "Auth Components Test Suite RegistrationComponent should validate required fields for registration form",
            "value": "Auth Components Test Suite Registration Component should validate required fields for registration form"
          },
          {
            "name": "Auth Components Test Suite RegistrationComponent should display a success message on valid registration",
            "value": "Auth Components Test Suite Registration Component should display a success message on valid registration"
          },
          {
            "name": "Auth Components Test Suite RegistrationComponent should display an error message for invalid registration form",
            "value": "Auth Components Test Suite Registration Component should display an error message for invalid registration form"
          }
         
        ]
    }
  ]
},
{
    day: 29,
    dayWiseTestcase: [
      {
        fileName: [
          "day_29.spec.ts"
        ],
        testcases: [
          {
            "name": "AuthService should be created",
            "value": "Auth Service should be created"
          },
          {
            "name": "AuthService login should make a POST request to login",
            "value": "Auth Service login should make a POST request to login"
          },
          {
            "name": "AuthService getToken should get the token from localStorage",
            "value": "Auth Service get Token should get the token from localStorage"
          },
          {
            "name": "AuthService createUser should make a POST request to create a user",
            "value": "Auth Service create User should make a POST request to create a user"
          },
          {
            "name": "LoginComponent should create the component",
            "value": "Login Component should create the component"
          },
          {
            "name": "LoginComponent ngOnInit should initialize the userForm with empty fields and validators",
            "value": "Login Component ngOnInit should initialize the userForm with empty fields and validators"
          },
          {
            "name": "LoginComponent onSubmit should not call authService.login if the form is invalid",
            "value": "Login Component onSubmit should not call authService.login if the form is invalid"
          },
          {
            "name": "LoginComponent onSubmit should call authService.login with the login data if the form is valid",
            "value": "Login Component onSubmit should call authService.login with the login data if the form is valid"
          },
          {
            "name": "RegistrationComponent should create the component",
            "value": "Registration Component should create the component"
          },
          {
            "name": "RegistrationComponent ngOnInit should initialize the registrationForm with empty fields and validators",
            "value": "Registration Component ngOnInit should initialize the registrationForm with empty fields and validators"
          }
        ]
      }
    ]
  },
{
    day: 30,
    dayWiseTestcase: [
      {
        fileName: [
          "day_30.spec.ts"
        ],
        testcases: [
          {
            "name": "DashboardComponent should create the component",
            "value": "Dashboard Component should create the component"
          },
          {
            "name": "DashboardComponent ngOnInit should load teacher data if role is TEACHER",
            "value": "Dashboard Component ngOnInit should load teacher data if role is TEACHER"
          },
          {
            "name": "DashboardComponent ngOnInit should not call loadTeacherData if role is not TEACHER",
            "value": "Dashboard Component ngOnInit should not call load Teacher Data if role is not TEACHER"
          },
          {
            "name": "DashboardComponent loadTeacherData should load teacher details",
            "value": "Dashboard Component load Teacher Data should load teacher details"
          },
          {
            "name": "DashboardComponent loadTeacherData should load courses",
            "value": "Dashboard Component load Teacher Data should load courses"
          },
          {
            "name": "DashboardComponent loadTeacherData should load all students",
            "value": "Dashboard Component load Teacher Data should load all students"
          },
          {
            "name": "CourseCreateComponent should create the component",
            "value": "Course Create Component should create the component"
          },
          {
            "name": "CourseCreateComponent should initialize the form",
            "value": "Course Create Component should initialize the form"
          },
          {
            "name": "CourseCreateComponent should submit the form and call addCourse API",
            "value": "Course Create Component should submit the form and call addCourse API"
          }
        ]
      }
    ]
  },
{
    day: 31,
    dayWiseTestcase: [
      {
        fileName: [
          "day_31.spec.ts"
        ],
        testcases: [
          {
            "name": "DashboardComponent should create the component",
            "value": "Dashboard Component should create the component"
          },
          {
            "name": "DashboardComponent should fetch student details on initialization",
            "value": "Dashboard Component should fetch student details on initialization"
          },
          {
            "name": "DashboardComponent should fetch courses and enrollments for a student",
            "value": "Dashboard Component should fetch courses and enrollments for a student"
          },
          {
            "name": "DashboardComponent should handle error when fetching student details",
            "value": "Dashboard Component should handle error when fetching student details"
          },
          {
            "name": "StudentEditComponent should create the component",
            "value": "Student Edit Component should create the component"
          },
          {
            "name": "StudentEditComponent should initialize the form on ngOnInit",
            "value": "Student Edit Component should initialize the form on ngOnInit"
          },
          {
            "name": "StudentEditComponent should load student details on loadStudentDetails",
            "value": "Student Edit Component should load student details on loadStudentDetails"
          },
          {
            "name": "StudentEditComponent should load user details on loadStudentDetails",
            "value": "Student Edit Component should load user details on loadStudentDetails"
          },
          {
            "name": "StudentEditComponent should submit valid form and call updateStudent API",
            "value": "Student Edit Component should submit valid form and call updateStudent API"
          }
        ]
      }
    ]
  },
{
    day: 32,
    dayWiseTestcase: [
      {
        fileName: [
          "day_32.spec.ts"
        ],
        testcases: [
          {
            "name": "TeacherEditComponent should create the component",
            "value": "Teacher Edit Component should create the component"
          },
          {
            "name": "TeacherEditComponent should initialize the form and load teacher details",
            "value": "Teacher Edit Component should initialize the form and load teacher details"
          },
          {
            "name": "TeacherEditComponent should submit valid form and call updateTeacher API",
            "value": "Teacher Edit Component should submit valid form and call updateTeacher API"
          },
          {
            "name": "TeacherEditComponent should handle error when loading teacher details fails",
            "value": "Teacher Edit Component should handle error when loading teacher details fails"
          },
          {
            "name": "DashboardComponent should create the component",
            "value": "Dashboard Component should create the component "
          },
          {
            "name": "DashboardComponent should delete a teacher",
            "value": "Dashboard Component should delete a teacher"
          },
          {
            "name": "DashboardComponent should delete a course",
            "value": "Dashboard Component should delete a course"
          }
        ]
      }
    ]
  }

]

module.exports = {
  noOfDay,
  testSuites
};
