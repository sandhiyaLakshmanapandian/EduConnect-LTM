package com.edutech.progressive.service.impl;

import java.util.Collections;
import java.util.Locale;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.edutech.progressive.dto.UserRegistrationDTO;

import com.edutech.progressive.entity.Student;
import com.edutech.progressive.entity.Teacher;
import com.edutech.progressive.entity.User;

import com.edutech.progressive.repository.StudentRepository;
import com.edutech.progressive.repository.TeacherRepository;
import com.edutech.progressive.repository.UserRepository;

@Service
public class UserLoginServiceImpl implements UserDetailsService {

    private final UserRepository userRepository;

    private final StudentRepository studentRepository;

    private final TeacherRepository teacherRepository;

    private final PasswordEncoder passwordEncoder;

    public UserLoginServiceImpl(
            UserRepository userRepository,
            StudentRepository studentRepository,
            TeacherRepository teacherRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.studentRepository = studentRepository;
        this.teacherRepository = teacherRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public User createUser(User user) {

        if (user == null
                || user.getUsername() == null
                || user.getUsername().trim().isEmpty()
                || user.getPassword() == null
                || user.getPassword().isEmpty()) {

            throw new IllegalArgumentException(
                    "Username and password are required");
        }

        if (userRepository.existsByUsername(user.getUsername())) {

            throw new IllegalArgumentException(
                    "Username already exists");
        }

        if (!"STUDENT".equals(user.getRole())
                && !"TEACHER".equals(user.getRole())) {

            throw new IllegalArgumentException(
                    "Invalid role");
        }

        user.setPassword(
                passwordEncoder.encode(user.getPassword()));

        return userRepository.save(user);
    }

    @Transactional
    public void registerUser(UserRegistrationDTO dto) {

        if (dto == null) {

            throw new IllegalArgumentException(
                    "Registration details are required");
        }

        if (dto.getUsername() == null
                || dto.getUsername().trim().isEmpty()
                || dto.getPassword() == null
                || dto.getPassword().isEmpty()
                || dto.getRole() == null) {

            throw new IllegalArgumentException(
                    "Username, password and role are required");
        }

        String username = dto.getUsername().trim();

        String role = dto.getRole()
                .trim()
                .toUpperCase(Locale.ROOT);

        if (!role.equals("STUDENT")
                && !role.equals("TEACHER")) {

            throw new IllegalArgumentException(
                    "Only STUDENT and TEACHER roles are supported");
        }

        if (userRepository.existsByUsername(username)) {

            throw new IllegalArgumentException(
                    "Username already exists");
        }

        if (dto.getEmail() == null
                || dto.getEmail().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Email is required");
        }

        if (dto.getFullName() == null
                || dto.getFullName().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Full name is required");
        }

        if (studentRepository.findByEmail(dto.getEmail()).isPresent()
                || teacherRepository.findByEmail(dto.getEmail()).isPresent()) {

            throw new IllegalArgumentException(
                    "Email already exists");
        }

        User user = new User();

        user.setUsername(username);

        user.setPassword(
                passwordEncoder.encode(dto.getPassword()));

        user.setRole(role);

        if (role.equals("STUDENT")) {

            Student student = new Student();

            student.setFullName(dto.getFullName());

            student.setContactNumber(dto.getContactNumber());

            student.setEmail(dto.getEmail());

            student.setAddress(dto.getAddress());

            student.setDateOfBirth(dto.getDateOfBirth());

            Student savedStudent =
                    studentRepository.save(student);

            user.setStudent(savedStudent);

            user.setReferenceId(
                    savedStudent.getStudentId());

        } else {

            Teacher teacher = new Teacher();

            teacher.setFullName(dto.getFullName());

            teacher.setContactNumber(dto.getContactNumber());

            teacher.setEmail(dto.getEmail());

            teacher.setSubject(dto.getSubject());

            teacher.setYearsOfExperience(
                    dto.getYearsOfExperience() == null
                            ? 0
                            : dto.getYearsOfExperience());

            Teacher savedTeacher =
                    teacherRepository.save(teacher);

            user.setTeacher(savedTeacher);

            user.setReferenceId(
                    savedTeacher.getTeacherId());
        }

        userRepository.save(user);
    }

    @Transactional(readOnly = true)
    public User getUserByUsername(String username) {

        if (username == null) {
            return null;
        }

        return userRepository.findByUsername(username);
    }

    @Transactional(readOnly = true)
    public User getUserDetails(int userId) {

        return userRepository.findById(userId)
                .orElseThrow(()->new RuntimeException("User not found with ID: "+userId));
    }

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String identifier)
            throws UsernameNotFoundException {

        User user = userRepository.findByUsername(identifier);

        if (user == null) {

            throw new UsernameNotFoundException(
                    "User not found: " + identifier);
        }

        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                Collections.singletonList(
                        new SimpleGrantedAuthority(
                                "ROLE_" + user.getRole())));
    }
}