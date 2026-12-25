::: {align="center"}
# 🌱 AgriNexus

### Team Role Classification & Responsibilities

**Project Team Structure • Professional Role Assignment • Responsibility
Overview**

------------------------------------------------------------------------
:::

## 1. Introduction

This document presents the official role classification for the
**AgriNexus Agricultural Problem Analysis and Advisory System** project.
It identifies each team member's assigned professional role, department,
and core responsibilities to establish clear ownership and support
effective collaboration.

## 2. Team Structure at a Glance

``` mermaid
flowchart TB
    PM["Enjifeto Abdella<br/>Project Manager"]
    PM --> FE["Elabem Medfer<br/>Frontend / Desktop Developer"]
    PM --> AG["elsa_dev<br/>Agricultural Domain & Rule Engine"]
    PM --> BE["eunuch muhdin<br/>Backend / API Engineer"]
    PM --> DB["kido2116<br/>Database & Infrastructure Engineer"]
    PM --> QA["Kidest Tilahan<br/>QA & Technical Documentation"]

    classDef lead fill:#17365D,color:#fff,stroke:#10243A,stroke-width:2px
    classDef team fill:#EAF2F8,color:#17365D,stroke:#5B83A6,stroke-width:1px
    class PM lead
    class FE,AG,BE,DB,QA team
```

*Figure 1. AgriNexus project reporting and team structure. The Project
Manager coordinates the five specialist workstreams.*

## 3. Team Role Classification

  ------------------------------------------------------------------------
                     \# Team Member      Professional     Department
                                         Role             
  --------------------- ---------------- ---------------- ----------------
                      1 **Enjifeto       Project Manager  Project
                        Abdella**        (PM)             Management

                      2 **Elabem         Frontend /       Desktop
                        Medfer**         Desktop          Application
                                         Application      Development
                                         Developer        

                      3 **elsa_dev**     Agricultural     Agricultural
                                         Domain           Knowledge & Rule
                                         Specialist &     Engine
                                         Rule Engine      
                                         Developer        

                      4 **eunuch         Backend          Backend & API
                        muhdin**         Developer / API  Development
                                         Engineer         

                      5 **kido2116**     Database         Database &
                                         Administrator    Infrastructure
                                         (DBA) &          
                                         Infrastructure   
                                         Engineer         

                      6 **Kidest         Quality          Quality
                        Tilahan**        Assurance (QA)   Assurance &
                                         Engineer &       Documentation
                                         Technical        
                                         Documentation    
                                         Specialist       
  ------------------------------------------------------------------------

## 4. Professional Role Profiles

### 4.1 Enjifeto Abdella --- Project Manager (PM)

**Department:** Project Management

**Role objective:** Provide project leadership, coordinate team
activities, and ensure that project goals and milestones are achieved.

**Key responsibilities** - Plan and coordinate project activities,
milestones, and schedules. - Allocate tasks and monitor team progress. -
Lead communication, collaboration, and project-level decisions. -
Identify risks, resolve blockers, and manage dependencies. - Coordinate
integration activities and project delivery.

### 4.2 Elabem Medfer --- Frontend / Desktop Application Developer

**Department:** Desktop Application Development

**Role objective:** Design and implement the desktop user experience for
the AgriNexus system.

**Key responsibilities** - Develop the desktop interface using JavaFX. -
Build application dashboards, navigation, and reusable UI components. -
Create forms for crop and agricultural-problem information. - Present
analysis results and recommendations clearly. - Integrate the desktop
application with backend APIs. - Implement input validation and
user-friendly error messages.

### 4.3 elsa_dev --- Agricultural Domain Specialist & Rule Engine Developer

**Department:** Agricultural Knowledge & Rule Engine

**Role objective:** Structure agricultural knowledge and implement
transparent, predefined rules for analyzing reported crop problems.

**Key responsibilities** - Organize agricultural knowledge about crops,
symptoms, pests, diseases, and soil conditions. - Define rule
conditions, matching logic, and analysis outcomes. - Implement the
rule-based evaluation process. - Provide understandable explanations for
rule matches. - Connect recommendations to supporting agricultural
references. - Test rule behavior and edge cases.

### 4.4 eunuch muhdin --- Backend Developer / API Engineer

**Department:** Backend & API Development

**Role objective:** Build backend services and APIs that connect the
desktop application with the system's business logic and data layer.

**Key responsibilities** - Develop backend services using Spring Boot. -
Design and implement REST API endpoints. - Define request and response
models. - Integrate application services and the agricultural rule
engine. - Implement input validation and consistent error handling. -
Maintain API documentation and automated tests.

### 4.5 kido2116 --- Database Administrator (DBA) & Infrastructure Engineer

**Department:** Database & Infrastructure

**Role objective:** Design, configure, and maintain the database and
persistence infrastructure required by AgriNexus.

**Key responsibilities** - Design and maintain the MySQL database
schema. - Define tables, relationships, and data constraints. - Manage
database versioning and migrations using Flyway. - Support repository
and persistence implementation. - Configure database connectivity and
development environments. - Maintain data integrity and document backup
considerations. - Protect credentials and sensitive configuration.

### 4.6 Kidest Tilahan --- Quality Assurance (QA) Engineer & Technical Documentation Specialist

**Department:** Quality Assurance & Documentation

**Role objective:** Verify that AgriNexus meets its requirements and
provide clear technical and user documentation.

**Key responsibilities** - Prepare test plans, test cases, and
acceptance criteria. - Test desktop workflows, APIs, database
operations, and rule-engine behavior. - Perform integration and
regression testing. - Identify, document, and track software defects. -
Verify fixes and maintain test records. - Prepare installation
instructions, user guides, and technical documentation. - Support
project release-readiness reviews.

## 5. Role Ownership Matrix

  -----------------------------------------------------------------------
  Project activity                    Primary responsible role
  ----------------------------------- -----------------------------------
  Project planning and coordination   Project Manager

  Desktop UI and user workflows       Frontend / Desktop Application
                                      Developer

  Agricultural knowledge and analysis Agricultural Domain & Rule Engine
  rules                               Developer

  Backend services and REST APIs      Backend Developer / API Engineer

  Database schema and persistence     DBA & Infrastructure Engineer

  Testing and technical documentation QA Engineer & Documentation
                                      Specialist
  -----------------------------------------------------------------------

*All roles are expected to collaborate when a task affects another
team's component, interface, or deliverable.*

## 6. Collaboration and Accountability

To maintain effective teamwork, each member is expected to:

-   Work within the responsibilities of their assigned role.
-   Communicate progress, upcoming tasks, and blockers.
-   Coordinate changes that affect other project components.
-   Follow the team's Git and GitHub contribution practices.
-   Test and review work before requesting integration.
-   Keep relevant technical decisions and documentation up to date.

## 7. Role Classification Disclaimer

The role titles in this document are recommended professional
classifications based on the responsibilities assigned within the
AgriNexus project. They describe project duties and ownership; they are
not claims about individual qualifications, certifications, or prior
professional experience.

------------------------------------------------------------------------

::: {align="center"}
**AgriNexus**\
*Clear roles. Shared responsibility. Better collaboration.*
:::

## Document Control

  Field             Description
  ----------------- ---------------------------------------------
  Project           AgriNexus
  Document title    Team Role Classification & Responsibilities
  Project Manager   Enjifeto Abdella
  Team members      6
  Document status   Team role classification
