import { BrowserRouter, Routes, Route } from "react-router-dom";

import Header from "./components/Header";
import Navbar from "./components/Navbar";
import Footer from "./components/footer";
import Acerca_de_nosotros from "./components/Acerca_de_nosotros";

import Inicio from "./pages/Inicio";
import Dashboard from "./pages/Dashboard";
import Usuarios from "./pages/Usuarios";
import Aprendices from "./pages/Aprendices";
import Instructores from "./pages/Instructores";
import Fichas from "./pages/Fichas";
import Competencias from "./pages/competencias";
import Evaluaciones from "./pages/Evaluaciones";

function App() {
  return (
    <BrowserRouter>
      <Header />
      <Navbar />

      <main>
        <Routes>
          <Route path="/" element={<Inicio />} />
          <Route path="/dashboard" element={<Dashboard />} />
          <Route path="/usuarios" element={<Usuarios />} />
          <Route path="/aprendices" element={<Aprendices />} />
          <Route path="/instructores" element={<Instructores />} />
          <Route path="/fichas" element={<Fichas />} />
          <Route path="/competencias" element={<Competencias />} />
          <Route path="/evaluaciones" element={<Evaluaciones />} />
          <Route path="/Acerca-de-nosotros" element={<Acerca_de_nosotros />} />
        </Routes>
      </main>

      <Footer />
    </BrowserRouter>
  );
}

export default App;
