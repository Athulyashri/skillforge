package com.skillforge.backend.config;

import java.util.Arrays;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.skillforge.backend.entity.Difficulty;
import com.skillforge.backend.entity.Question;
import com.skillforge.backend.entity.Subject;
import com.skillforge.backend.entity.Topic;
import com.skillforge.backend.repository.QuestionRepository;
import com.skillforge.backend.repository.SubjectRepository;
import com.skillforge.backend.repository.TopicRepository;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(SubjectRepository subjectRepo, TopicRepository topicRepo, QuestionRepository questionRepo) {
        return args -> {
            if (subjectRepo.count() == 0) {
                List<String> subjectNames = Arrays.asList(
                    "Java", "C", "Python", "C++", "DBMS", 
                    "Operating Systems", "Computer Networks", "OOP"
                );
                for (String name : subjectNames) {
                    Subject s = new Subject();
                    s.setName(name);
                    subjectRepo.save(s);
                }
            }

            Subject javaSubject = subjectRepo.findAll().stream()
                    .filter(s -> "Java".equals(s.getName()))
                    .findFirst()
                    .orElse(null);

            if (javaSubject != null && topicRepo.count() == 0) {
                List<String> javaTopics = Arrays.asList(
                    "Java Basics", "OOP", "Classes and Objects", "Inheritance",
                    "Polymorphism", "Encapsulation", "Abstraction", "Strings",
                    "Arrays", "Exception Handling", "Collections", "Multithreading", "JDBC"
                );
                for (String tName : javaTopics) {
                    Topic t = new Topic();
                    t.setName(tName);
                    t.setSubject(javaSubject);
                    topicRepo.save(t);
                }
            }

            if (javaSubject != null && questionRepo.count() == 0) {
                List<Topic> topics = topicRepo.findBySubjectId(javaSubject.getId());
                Topic basics = topics.stream().filter(t -> t.getName().equals("Java Basics")).findFirst().orElse(null);
                Topic oop = topics.stream().filter(t -> t.getName().equals("OOP")).findFirst().orElse(null);
                Topic inherit = topics.stream().filter(t -> t.getName().equals("Inheritance")).findFirst().orElse(null);
                Topic exc = topics.stream().filter(t -> t.getName().equals("Exception Handling")).findFirst().orElse(null);
                Topic coll = topics.stream().filter(t -> t.getName().equals("Collections")).findFirst().orElse(null);
                Topic multi = topics.stream().filter(t -> t.getName().equals("Multithreading")).findFirst().orElse(null);
                Topic jdbc = topics.stream().filter(t -> t.getName().equals("JDBC")).findFirst().orElse(null);

                // 10 EASY
                createQ(questionRepo, javaSubject, basics, Difficulty.EASY, "What is the size of int variable?", "8 bit", "16 bit", "32 bit", "64 bit", "C", "In Java, int is 32 bits.");
                createQ(questionRepo, javaSubject, basics, Difficulty.EASY, "What is the default value of local variables?", "null", "0", "Depends on data type", "Not assigned", "D", "Local variables are not assigned a default value.");
                createQ(questionRepo, javaSubject, basics, Difficulty.EASY, "Which keyword is used to define a class in Java?", "class", "Class", "define", "struct", "A", "The 'class' keyword is used to declare a class.");
                createQ(questionRepo, javaSubject, basics, Difficulty.EASY, "Is Java case-sensitive?", "Yes", "No", "Partially", "Only in variable names", "A", "Java is a case-sensitive language.");
                createQ(questionRepo, javaSubject, basics, Difficulty.EASY, "Which component is used to compile, debug and execute Java programs?", "JRE", "JIT", "JDK", "JVM", "C", "JDK contains tools to compile and run.");
                createQ(questionRepo, javaSubject, basics, Difficulty.EASY, "What is the extension of Java code files?", ".txt", ".js", ".class", ".java", "D", "Source code files end with .java");
                createQ(questionRepo, javaSubject, basics, Difficulty.EASY, "What is the extension of compiled Java classes?", ".txt", ".js", ".class", ".java", "C", "Compiled files end with .class");
                createQ(questionRepo, javaSubject, oop, Difficulty.EASY, "Which principle restricts access to some of an object's components?", "Polymorphism", "Inheritance", "Encapsulation", "Abstraction", "C", "Encapsulation hides data.");
                createQ(questionRepo, javaSubject, oop, Difficulty.EASY, "What creates an object in Java?", "new keyword", "class keyword", "create keyword", "object keyword", "A", "The new keyword instantiates objects.");
                createQ(questionRepo, javaSubject, oop, Difficulty.EASY, "What is the root class of all classes in Java?", "String", "Object", "System", "Main", "B", "Object is the superclass of all classes.");

                // 10 INTERMEDIATE
                createQ(questionRepo, javaSubject, inherit, Difficulty.INTERMEDIATE, "Does Java support multiple inheritance with classes?", "Yes", "No", "Only for abstract classes", "Only for final classes", "B", "Java does not support multiple inheritance with classes to avoid diamond problem.");
                createQ(questionRepo, javaSubject, oop, Difficulty.INTERMEDIATE, "Which concept allows the same method name with different parameters?", "Inheritance", "Method Overloading", "Encapsulation", "Abstraction", "B", "Method overloading is compile-time polymorphism.");
                createQ(questionRepo, javaSubject, inherit, Difficulty.INTERMEDIATE, "Which keyword is used to inherit a class?", "extends", "implements", "inherits", "super", "A", "extends is used for class inheritance.");
                createQ(questionRepo, javaSubject, oop, Difficulty.INTERMEDIATE, "What happens if a class does not have any constructor?", "Compilation error", "Runtime error", "Compiler provides a default constructor", "JVM provides a constructor", "C", "The compiler adds a no-arg default constructor automatically.");
                createQ(questionRepo, javaSubject, exc, Difficulty.INTERMEDIATE, "Which block is always executed whether exception is thrown or not?", "try", "catch", "finally", "throw", "C", "finally block is always executed.");
                createQ(questionRepo, javaSubject, exc, Difficulty.INTERMEDIATE, "What is the base class for Error and Exception?", "RuntimeException", "Throwable", "Catchable", "Object", "B", "Throwable is the root of the exception hierarchy.");
                createQ(questionRepo, javaSubject, coll, Difficulty.INTERMEDIATE, "Which collection does not allow duplicates?", "List", "Set", "Map", "Queue", "B", "Set is a collection that cannot contain duplicate elements.");
                createQ(questionRepo, javaSubject, coll, Difficulty.INTERMEDIATE, "Which List implementation provides fast insertion and deletion?", "ArrayList", "Vector", "LinkedList", "Stack", "C", "LinkedList provides O(1) insertions/deletions at ends.");
                createQ(questionRepo, javaSubject, coll, Difficulty.INTERMEDIATE, "What does Map interface store?", "Single elements", "Key-Value pairs", "Array elements", "Node elements", "B", "Maps store mappings from keys to values.");
                createQ(questionRepo, javaSubject, oop, Difficulty.INTERMEDIATE, "Which keyword stops a method from being overridden?", "static", "abstract", "final", "private", "C", "final methods cannot be overridden.");

                // 10 DIFFICULT
                createQ(questionRepo, javaSubject, multi, Difficulty.DIFFICULT, "Which method is used to start a thread?", "run()", "start()", "init()", "execute()", "B", "start() creates a new thread and calls run().");
                createQ(questionRepo, javaSubject, multi, Difficulty.DIFFICULT, "What state does a thread enter when wait() is called?", "Runnable", "Running", "Waiting", "Dead", "C", "It enters the waiting state until notify().");
                createQ(questionRepo, javaSubject, multi, Difficulty.DIFFICULT, "Which keyword provides mutual exclusion in Java?", "volatile", "atomic", "synchronized", "transient", "C", "synchronized keyword achieves thread safety.");
                createQ(questionRepo, javaSubject, jdbc, Difficulty.DIFFICULT, "Which interface executes parameterized SQL queries?", "Statement", "PreparedStatement", "CallableStatement", "ResultSet", "B", "PreparedStatement allows precompiled parameterized queries.");
                createQ(questionRepo, javaSubject, coll, Difficulty.DIFFICULT, "Which Map implementation is synchronized?", "HashMap", "TreeMap", "Hashtable", "LinkedHashMap", "C", "Hashtable is synchronized.");
                createQ(questionRepo, javaSubject, coll, Difficulty.DIFFICULT, "What is the default load factor in HashMap?", "0.5", "0.75", "1.0", "1.5", "B", "Default load factor is 0.75.");
                createQ(questionRepo, javaSubject, exc, Difficulty.DIFFICULT, "Can we throw multiple exceptions in a single throws clause?", "Yes, separated by commas", "No", "Yes, separated by semicolons", "Only unchecked exceptions", "A", "Multiple exceptions can be declared using commas.");
                createQ(questionRepo, javaSubject, oop, Difficulty.DIFFICULT, "Which classloader loads core Java classes?", "Extension ClassLoader", "System ClassLoader", "Bootstrap ClassLoader", "App ClassLoader", "C", "Bootstrap ClassLoader loads rt.jar classes.");
                createQ(questionRepo, javaSubject, basics, Difficulty.DIFFICULT, "What is the purpose of volatile keyword?", "To make variables thread-local", "To indicate variables may be changed asynchronously", "To serialize objects", "To prevent garbage collection", "B", "volatile ensures visibility of changes across threads.");
                createQ(questionRepo, javaSubject, basics, Difficulty.DIFFICULT, "Which memory area stores objects in Java?", "Stack", "Heap", "PermGen", "Metaspace", "B", "Objects are allocated in Heap memory.");
            }
        };
    }

    private void createQ(QuestionRepository repo, Subject s, Topic t, Difficulty d, String txt, String a, String b, String c, String optD, String ans, String exp) {
        Question q = new Question();
        q.setSubject(s);
        q.setTopic(t);
        q.setDifficulty(d);
        q.setQuestionText(txt);
        q.setOptionA(a);
        q.setOptionB(b);
        q.setOptionC(c);
        q.setOptionD(optD);
        q.setCorrectAnswer(ans);
        q.setExplanation(exp);
        repo.save(q);
    }
}