
```mermaid
classDiagram

namespace models["Modelos"] {
	class Universidad {
		-Universidad INSTANCE
		+getInstance() Universidad
		+inscribirAlumno(Alumno a) void
		+agregarCarrera(Carrera a) void
	}
	class Carrera {
		-int id
		-String nombre
		-int duracion
		-PlanDeEstudio plan_de_estudio
		-List<Materia> materias
		+inscribirAlumno(Alumno alumno) boolean
	}
	class Materia {
		-int id
		-String nombre
		-int cuatrimestre
		-boolean optativa
		-boolean promocionable
		-List<Materia> correlativas
	}
	class Alumno {
		-String nombre
		-String apellido
		-int dni
		-Carrera carrera
		-List<Cursada> cursadas
	}
	class Cursada {
		-Materia materia
		-Alumno alumno
		-EstadoCursada estado
		+rendirParcial(float nota)
		+rendirFinal(float nota)
	}
	class PlanDeEstudio {
		-int id
		-int cant_optativas
		-CondInscripcion cond_inscripcion
		-List<Materia> materias_obligatorias
		-List<Materia> materias_optativas
	}
}
Universidad --> Carrera : agregarCarrera()
Universidad --> Alumno : inscribirAlumno()
Carrera "1..n"*-- Materia : materias
Carrera "1"o-- PlanDeEstudio : plan_de_estudio
Materia "0..n"o-- Materia : correlativas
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
		+CondInscripcion INSTANCE
		+getInstance() CondInscripcion
		+puedeInscribirse(Alumno a,Materia m) boolean
	}
	class CondInscripcionB {
		+CondInscripcion INSTANCE
		+getInstance() CondInscripcion
		+puedeInscribirse(Alumno a,Materia m) boolean
	}
	class CondInscripcionC {
		+CondInscripcion INSTANCE
		+getInstance() CondInscripcion
		+puedeInscribirse(Alumno a,Materia m) boolean
	}
	class CondInscripcionD {
		+CondInscripcion INSTANCE
		+getInstance() CondInscripcion
		+puedeInscribirse(Alumno a,Materia m) boolean
	}
	class CondInscripcionE {
		+CondInscripcion INSTANCE 
		+getInstance() CondInscripcion
		+puedeInscribirse(Alumno a,Materia m) boolean
	}
}
CondInscripcion <|-- CondInscripcionA
CondInscripcion <|-- CondInscripcionB
CondInscripcion <|-- CondInscripcionC
CondInscripcion <|-- CondInscripcionD
CondInscripcion <|-- CondInscripcionE
PlanDeEstudio "1"o-- CondInscripcion : cond_inscripcion

namespace models.states["Patron de Estado"] {
	class EstadoCursada {
		<<interface>>
		+getInstance()* EstadoCursada
		+cargarParcial(Alumno a, int n)* bool
		+cargarFinal(Alumno a, int n)* bool
	}
	class EstadoInscripto {
		+EstadoCursada INSTANCE
		+getInstance() EstadoCursada
		+cargarParcial(Alumno a, int n) bool
		+cargarFinal(Alumno a, int n) bool
	}
	class EstadoParcialAprobado {
		+EstadoCursada INSTANCE
		+getInstance() EstadoCursada
		+cargarParcial(Alumno a, int n) bool
		+cargarFinal(Alumno a, int n) bool
	}
	class EstadoParcialDesaprobado {
		+EstadoCursada INSTANCE
		+getInstance() EstadoCursada
		+cargarParcial(Alumno a, int n) bool
		+cargarFinal(Alumno a, int n) bool
	}
	class EstadoRegularizado {
		+EstadoCursada INSTANCE
		+getInstance() EstadoCursada
		+cargarParcial(Alumno a, int n) bool
		+cargarFinal(Alumno a, int n) bool
	}
	class EstadoDesaprobado {
		+EstadoCursada INSTANCE
		+getInstance() EstadoCursada
		+cargarParcial(Alumno a, int n) bool
		+cargarFinal(Alumno a, int n) bool
	}
	class EstadoPromocionado {
		+EstadoCursada INSTANCE
		+getInstance() EstadoCursada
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
Cursada "1"o-- EstadoCursada : estado

namespace models.builders["Constructores"] {
	class MateriaBuilder {
		-String nombre
		-int cuatrimestre
		-boolean optativa
		-boolean promocionable
		+esOptativa(boolean optativa)
		+esPromocionable(boolean promocionable)
		+agregarCorrelativa(Materia materia)
		+build() Materia
	}
	class PlanEstudioBuilder {
		-List<Materia> materias_obligatorias
		-List<Materia> materias_optativas
		-int cant_optativas
		-CondInscripcion condicion_inscripcion
		+agregarMateriaObligatoria(Materia materia)
		+agregarMateriaOptativa(Materia materia)
		+cantidadOptativas(int cantidad)
		+condicionInscripcion(CondInscripcion condicion)
		+build() PlanDeEstudio
	}
}
MateriaBuilder ..> Materia : crea
PlanEstudioBuilder ..> PlanDeEstudio : crea
```
