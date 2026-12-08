
```mermaid
classDiagram

namespace models["Modelos"] {
	class Carrera {
		-String nombre
		+setCondInscripcion(CondInscripcion condicion) void
		+inscribirAlumno(Alumno alumno) boolean
	}
	class Materia {
		-String nombre
	}
}
Carrera "1..n"*-- Materia : materias
Materia "0..n"o-- Materia : tiene_correlativa 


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
Carrera "1"o-- CondInscripcion : condInscripcion

namespace models.states["Patron de Estado"] {
	class Cursada {
		<<interface>>
		+getInstance()* Cursada
		+cargarParcial(Alumno a, int n)* bool
		+cargarFinal(Alumno a, int n)* bool
	}
	class CursadaInscripta {
		+getInstance() Cursada
		+cargarParcial(Alumno a, int n) bool
		+cargarFinal(Alumno a, int n) bool
	}
	class ParcialAprobado {
		+getInstance() Cursada
		+cargarParcial(Alumno a, int n) bool
		+cargarFinal(Alumno a, int n) bool
	}
	class ParcialDesaprobado {
		+getInstance() Cursada
		+cargarParcial(Alumno a, int n) bool
		+cargarFinal(Alumno a, int n) bool
	}
	class CursadaRegularizada {
		+getInstance() Cursada
		+cargarParcial(Alumno a, int n) bool
		+cargarFinal(Alumno a, int n) bool
	}
	class CursadaDesaprobada {
		+getInstance() Cursada
		+cargarParcial(Alumno a, int n) bool
		+cargarFinal(Alumno a, int n) bool
	}
	class CursadaPromocionada {
		+getInstance() Cursada
		+cargarParcial(Alumno a, int n) bool
		+cargarFinal(Alumno a, int n) bool
	}
}
Cursada <|-- CursadaInscripta
Cursada <|-- ParcialAprobado
Cursada <|-- ParcialDesaprobado
Cursada <|-- CursadaRegularizada
Cursada <|-- CursadaDesaprobada
Cursada <|-- CursadaPromocionada
Materia "1"o-- Cursada : estadoCursada

namespace views["Vistas"] {
	class MainWindow {
		+String name
	}
}

namespace controllers["Controladores"] {
	class InscripcionController {
		+String name
	}
}
```
