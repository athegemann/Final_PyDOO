
```mermaid
classDiagram

namespace models["Modelos"] {
	class Universidad {
		-String nombre
		+inscribirAlumno(Alumno a) void
		+agregarCarrera(Carrera a) void
	}
	class Carrera {
		-int id
		-String nombre
		-int duracion
		+inscribirAlumno(Alumno alumno) boolean
	}
	class Materia {
		-int id
		-String nombre
		-boolean optativa
		-boolean promocionable
		-int cuatrimestre
	}
	class Alumno {
		-String nombre
		-String apellido
		-int dni
	}
	class Cursada {
		-int cuatrimestre
	}
	class PlanDeEstudio {
		-int id
		-int cantMinimaOptativas
	}
}
Carrera "1..n"*-- Materia : materias
Carrera "1"o-- PlanDeEstudio : plan_de_estudio
Materia "0..n"*-- Materia : tiene_correlativa 
Alumno "1"o-- Carrera : carrera
Alumno "0..n"*-- Cursada : cursadas
Cursada "1"o-- Materia : materia
Cursada "1"o-- Alumno : alumno
PlanDeEstudio "1..n"*-- Materia : materias_obligatorias
PlanDeEstudio "0..n"*-- Materia : materias_optativas

namespace models.strategy["Patron de Estrategia"] {
	class CondInscripcion {
		<<interface>>
		+puedeInscribirse(Alumno a,Materia m)* boolean
		+getInstance()* CondInscripcion
	}
	class CondInscripcionA {
		+CondInscripcion cond
		+getInstance() CondInscripcion
		+puedeInscribirse(Alumno a,Materia m) boolean
	}
	class CondInscripcionB {
		+CondInscripcion cond
		+getInstance() CondInscripcion
		+puedeInscribirse(Alumno a,Materia m) boolean
	}
	class CondInscripcionC {
		+CondInscripcion cond
		+getInstance() CondInscripcion
		+puedeInscribirse(Alumno a,Materia m) boolean
	}
	class CondInscripcionD {
		+CondInscripcion cond
		+getInstance() CondInscripcion
		+puedeInscribirse(Alumno a,Materia m) boolean
	}
	class CondInscripcionE {
		+CondInscripcion cond
		+getInstance() CondInscripcion
		+puedeInscribirse(Alumno a,Materia m) boolean
	}
}
CondInscripcion <|-- CondInscripcionA
CondInscripcion <|-- CondInscripcionB
CondInscripcion <|-- CondInscripcionC
CondInscripcion <|-- CondInscripcionD
CondInscripcion <|-- CondInscripcionE
PlanDeEstudio "1"o-- CondInscripcion : condInscripcion

namespace models.states["Patron de Estado"] {
	class EstadoCursada {
		<<interface>>
		+getInstance()* Cursada
		+cargarParcial(Alumno a, int n)* bool
		+cargarFinal(Alumno a, int n)* bool
	}
	class EstadoInscripto {
		+getInstance() Cursada
		+cargarParcial(Alumno a, int n) bool
		+cargarFinal(Alumno a, int n) bool
	}
	class EstadoParcialAprobado {
		+getInstance() Cursada
		+cargarParcial(Alumno a, int n) bool
		+cargarFinal(Alumno a, int n) bool
	}
	class EstadoParcialDesaprobado {
		+getInstance() Cursada
		+cargarParcial(Alumno a, int n) bool
		+cargarFinal(Alumno a, int n) bool
	}
	class EstadoRegularizado {
		+getInstance() Cursada
		+cargarParcial(Alumno a, int n) bool
		+cargarFinal(Alumno a, int n) bool
	}
	class EstadoDesaprobado {
		+getInstance() Cursada
		+cargarParcial(Alumno a, int n) bool
		+cargarFinal(Alumno a, int n) bool
	}
	class EstadoPromocionado {
		+getInstance() Cursada
		+cargarParcial(Alumno a, int n) bool
		+cargarFinal(Alumno a, int n) bool
	}
}
EstadoCursada <|-- EstadoInscripto
EstadoCursada <|-- EstadoParcialAprobado
EstadoCursada <|-- EstadoParcialDesaprobado
EstadoCursada <|-- EstadoRegularizado
EstadoCursada <|-- EstadoDesaprobado
EstadoCursada <|-- EstadoPromocionado
Cursada "1"o-- EstadoCursada : estadoCursada

namespace models.builders["Constructores"] {
	class MateriaBuilder {
		
	}
}
```
