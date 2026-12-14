# Glossary of terms

## Introduction

I thought it would help to compile a glossary of terms.

## Glossary

| Term | Definition | Examples |
| ---- | ---------- | -------- |
| Algorithm | An algorithm is a list of instructions | List algorithms (Quicksort, Quickselect, Binary Search), Tree algorithms (Binary search tree, Red-black tree), Graph algorithms (Snakes and ladders), Stack algorithms (mathematical expression parsing and evaluation), Queue algorithms (Priority queue), Cryptography algorithms (AddSubtract, ROT13, ROT88, XOR, RSA), Hash algorithms (MD5, SHA-256) |
| Binding | A program that interfaces with a program written in another language | Encrypt.java is a Java binding for encrypt.py |
| Cipher | A cipher is a cryptography algorithm. A cipher is an algorithm for encrypting or decrypting a message. | AddSubtract, ROT13, ROT88, XOR, RSA |
| Ciphertext | An encrypted message; encrypted information ||
| Computer | A computer is a machine that can be programmed. A basic computer includes a processor, memory, and a terminal. The processor fetches instructions from memory, decodes them, and then executes the instructions (a cycle called fetch-decode-execute). The terminal is used to interact with the user (read user input and display output to the user). | Laptop computer, desktop computer, tablet computer, cell phone, mobile device, smart TV, embedded computer, supercomputer, server, mainframe |
| Cryptography | Cryptography is the study of encryption and decryption. (Etymology: from the Ancient Greek words kruptos, which means "hidden" or "secret", and graphe, which means "writing".)| AddSubtract, ROT13, ROT88, XOR, RSA |
| Data structure | A data structure is a strategy for storing data | Arrays, lists (e.g. Python's built-in list type), linked lists, stacks, queues, maps, hash maps (e.g. java.util.HashMap), tree maps (e.g. java.util.TreeMap, which is based on a red-black tree), dictionaries (e.g. Python's built-in dict type), binary search trees, red-black trees, priority queues, graphs |
| Decode | To convert code into human-readable data | ASCII, Unicode, Base64 |
| Encode | To convert human-readable data into code | ASCII, Unicode, Base64 |
| Hash function | (1) A hash function is an algorithm that accepts an input of any size and produces a fixed-size output (2) A hash function is an algorithm that accepts a variable-size input and produces a fixed-size output | MD5, SHA-256 |
| Input validation | Input validation is the process of making sure that an input meets the requirements ||
| Keyword | A keyword is a reserved word (e.g. int, char, public, private, class, interface, extends, implements, static, void, etc). There are many definitions of "keyword", but I like this definition, because it's simple, easy to remember, and intuitive. The [Perl documentation](https://learn.perl.org/docs/keywords.html) appears to support this definition. | int, char, public, private, class, interface, extends, implements, static, void, [Java keywords](https://docs.oracle.com/javase/tutorial/java/nutsandbolts/_keywords.html), [Python keywords](https://docs.python.org/3/reference/lexical_analysis.html#keywords), [Perl keywords](https://learn.perl.org/docs/keywords.html), [Ruby keywords](https://docs.ruby-lang.org/en/master/syntax/keywords_rdoc.html) |
| Machine | A machine is something that does work for us | Computer, cell phone, TV, laundry machine, drying machine, dishwasher, lever, pulley, wheel, wheel and axle, wheelbarrow, shopping cart, bicycle, robot |
| Model | (1) An algorithm, a procedure, a system, a list of instructions (2) An algorithm that is used for prediction or explanation (3) A small-scale representation of something that is large (4) A concrete example of something abstract | A model for predicting the weather |
| Option | An option is a command-line argument that is prefixed by a single hyphen (-) or a double hyphen (--). A single hyphen denotes a short name (e.g. -v) and a double hyphen denotes a long name (e.g. --verbose). Options are distinguished from positional arguments, which are not prefixed by a hyphen. | In the commands, `python -c "print('hello world')"` and `python -m json data.json`, the options are -c and -m, and they both accept an argument. |
| Packet | A packet is a data structure that has a head and a body (also called a header and a payload) and is used in network programming. The header often contains a field that gives the packet size, or the offset of the message in an enclosing packet, which facilitates reading the packet or the message. | IP packet, UDP datagram, TCP segment, HTTP message, DNS packet, ICMP packet |
| Parser | A parser is a tool that processes an input and produces a parse tree or a parse result, which makes the input easier to work with and understand. (Etymology: from the Latin word "pars, partis" which means "part" or "parts") | Command-line argument parser, HTTP parser, HTML parser, XML parser, JSON parser, YAML parser, CSV parser, SQL parser, compilers and interpeters, lexical parser, syntax parser, natural language parser |
| Pipeline | A pipeline is a sequence of steps. It has a start and a finish. It has connotations of building and deploying. | Build pipeline, deploy pipeline, CI/CD pipeline |
| Plaintext | An unencrypted message; unencrypted information ||
| Pointer | A pointer is a variable that holds a memory address | C pointers, C++ pointers |
| Protocol | A protocol is a set of rules that allows a client and a server to communicate | IP, TCP, UDP, HTTP, HTTPS, FTP, SFTP, SOAP, SMTP, IMAP |
| Reference | A reference is a variable that holds the memory address of an object. It is the same thing as a C/C++ pointer, except that it has less features. | There are two main types of variables in the Java programming language: references and primitives. (Source: Java Language Specification [Chapter 4](https://docs.oracle.com/javase/specs/jls/se7/html/jls-4.html)). In Python, every variable is a reference to an object in memory. (Source: Python Language Reference [Chapter 3](https://docs.python.org/3/reference/datamodel.html#objects-values-and-types) and [Chapter 4](https://docs.python.org/3/reference/executionmodel.html#binding-of-names)) |
| Rule | A rule is an if statement | `if is_leap_year: print('There are 366 days in the year')` |
| Rule (absolute) | An absolute rule is a rule that has no exceptions | `if True: print('hello world')` |
| Syntax | (1) Syntax is the rules for arranging symbols in a computer program (2) Syntax is the rules or grammar of a programming language | [Python syntax](https://docs.python.org/3/reference/index.html), [Perl syntax](https://perldoc.perl.org/perlsyn), [Ruby syntax](https://docs.ruby-lang.org/en/master/syntax_rdoc.html) |
| System | (1) An algorithm, a procedure, a list of instructions (2) A set of parts that work together and form a whole | Operating system, computer system, system of linear equations, digestive system, respiratory system, systematic thinking |
| Variable | (1) A variable is a name-value pair. A variable has a name and a value. Sometimes, we say a variable has a name, a value, and a type. (2) A variable is a container that holds a value. (3) A variable is a symbol that stands for an unknown value. | Local variables, parameters, global variables, instance variables, class variables, pointers, references |
