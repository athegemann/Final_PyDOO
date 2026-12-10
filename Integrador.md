# Objetivo
Entregar el diseño (diagrama de clases) y la implementación en Java de la narrativa que se detalla a continuación:
## Requisitos del sistema
Una facultad requiere de un soporte informático para el manejo de los planes de estudio y de los alumnos de sus
carreras.
El sistema debe proveer los siguientes servicios:
- Agregar carreras.
- Definir el Plan de Estudios para cada carrera.Inscripción de alumnos a una carrera.
- Inscripción de alumnos a las materias de acuerdo al plan de estudios de la carrera.
- Inscribir un alumno en una materia si la puede cursar.
- Informar al alumno cuáles son las materias que está en condiciones de cursar.
- Verificar si el alumno finalizó la carrera.
## Estructura de la Carrera y Graduación
Cada carrera incluye materias obligatorias y materias optativas. Para graduarse un alumno debe aprobar todas las materias obligatorias de la carrera y aprobar una cierta cantidad de materias optativas (no la totalidad de las materias optativas). La cantidad de materias optativas depende de la carrera.
La creación de la entidad Plan de Estudios es compleja, ya que requiere configurar materias obligatorias, optativas, la cantidad mínima de optativas, y la estrategia de inscripción. Se debe aplicar algún mecanismo para facilitar y hacer más legible la construcción de los objetos PlanDeEstudios, especialmente para la configuración estática de la demo.
Para aprobar una materia se debe rendir primero un parcial y luego un final. Adicionalmente existe un régimen de promoción para algunas materias para aquellos alumnos que aprobaran la cursada (parcial).
Las condiciones para que un alumno pueda cursar una materia varían de acuerdo al plan de estudios de la carrera:
- CondicionInscripcionA: aprobó las cursadas de las correlativas.
- CondicionInscripcionB: aprobó los finales de las correlativas.
- CondicionInscripcionC: aprobó las cursadas de las correlativas y los finales de todas las materias de 5 cuatrimestres previos al que se quiere anotar.
- CondicionInscripcionD: aprobó las cursadas de las correlativas y los finales de todas las materias de 3 cuatrimestres previos al que se quiere anotar.
- CondicionInscripcionE: aprobó los finales de las correlativas y los finales de todas las materias de 3 cuatrimestres previos.
## Gestión de Cursadas
Para determinar si una cursada está aprobada (requisito clave para las correlativas), se debe modelar el ciclo de vida de la inscripción del alumno a la cursada de una materia. La clase Cursada mantendrá su estado y las transiciones válidas:

| Estado Condición   | Descripción                                                             |
| ------------------ | ----------------------------------------------------------------------- |
| Inscripto          | Inicio de la cursada.                                                   |
| ParcialAprobado    | Aprobó el parcial. Habilita a promoción o a la finalización de cursada. |
| ParcialDesaprobado | Desaprobó el parcial.                                                   |
| CursadaAprobada    | La cursada ha finalizado con éxito. Habilita a rendir el Examen Final.  |
| Promocionada       | Aprobó la materia por promoción. Se considera Final Aprobado.           |
| CursadaDesaprobada | No aprobó la cursada. Debe recursar.                                    |
## Funcionalidad Mínima a Entregar
Se requiere una Interface visual (Swing) para los siguientes puntos:
- Alta de alumnos.
- Alta de carreras y Planes de Estudio.
- Inscripción de un alumno a una carrera.
- Inscripción de un alumno a una materia.
- Verificar si un alumno terminó la carrera.
Configure de manera estática alumnos, carreras y planes de estudio, para poder demostrar el funcionamiento del sistema.