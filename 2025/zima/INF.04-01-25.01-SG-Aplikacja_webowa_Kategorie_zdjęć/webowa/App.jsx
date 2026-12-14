import { useState } from "react";
import "./App.css";
import "bootstrap/dist/css/bootstrap.css";

function App() {

  const [zdjecia, setZdjecia] = useState([
    {id: 0, alt: "Mak", filename: "obraz1.jpg", category:1, downloads: 35},
    {id: 1, alt:"Bukiet", filename: "obraz2.jpg", category: 1, downloads: 43},
    {id: 2, alt:"Dalmatyńczyk", filename: "obraz3.jpg", category:2, downloads: 2},
    {id: 3, alt:"Świnka morska", filename: "obraz4.jpg", category:2, downloads: 53},
    {id: 4, alt:"Rotwailer", filename: "obraz5.jpg", category:2, downloads: 43},
    {id: 5, alt:"Audi", filename: "obraz6.jpg", category:3, downloads: 11},
    {id: 6, alt:"kotki", filename: "obraz7.jpg", category:2, downloads: 22},
    {id: 7, alt:"Róża", filename: "obraz8.jpg", category:1, downloads: 33},
    {id: 8, alt:"Świnka morska", filename: "obraz9.jpg", category:2, downloads: 123},
    {id: 9, alt:"Foksterier", filename: "obraz10.jpg", category:2, downloads: 22},
    {id: 10, alt:"Szczeniak", filename: "obraz11.jpg", category:2, downloads: 12},
    {id: 11, alt:"Garbus", filename: "obraz12.jpg", category:3, downloads: 321}
  ]);

  const pobierzHandler = (id)=>{
      setZdjecia(zdjecia.map((zdjecie)=>(
        zdjecie.id === id ? {...zdjecie, downloads: zdjecie.downloads + 1} : zdjecie
      )))
  }
  const [kategorie, setKategorie] = useState([1,2,3]);

  const przelaczKategorie = (k)=>{
      if(kategorie.includes(k)){
        setKategorie(kategorie.filter((kategoria)=> kategoria !== k));
      }else{
        setKategorie([...kategorie, k]);
      }
  }

  const zfiltrowaneZdjecia = zdjecia.filter((zdjecie)=> kategorie.includes(zdjecie.category));

  return (
    <>
      <h1>Kategorie zdjęć</h1>
      <div className="form-check form-check-inline form-switch">
        <input className="form-check-input" type="checkbox" id="kwiaty" checked={kategorie.includes(1)} onChange={()=>przelaczKategorie(1)}/>
        <label className="form-check-label" htmlFor="kwiaty">
          Kwiaty
        </label>
      </div>
      <div className="form-check form-check-inline form-switch">
        <input className="form-check-input" type="checkbox" id="zwierzeta" checked={kategorie.includes(2)} onChange={()=>przelaczKategorie(2)}/>
        <label className="form-check-label" htmlFor="zwierzeta">
          Zwierzęta
        </label>
      </div>
      <div className="form-check form-check-inline form-switch">
        <input className="form-check-input" type="checkbox" id="samochody" checked={kategorie.includes(3)} onChange={()=>przelaczKategorie(3)}/>
        <label className="form-check-label" htmlFor="samochody">
          Samochody
        </label>
      </div>
      <br></br>
      {zfiltrowaneZdjecia.map((zdjecie)=>(
        <div style={{float: 'left'}}>
          <img src={"src/assets/"+zdjecie.filename} alt={zdjecie.alt} style={{margin: "5px", borderRadius: '12px'}}/>
          <h4>Pobrań: {zdjecie.downloads}</h4>
          <button type="button" className="btn btn-success" onClick={()=> pobierzHandler(zdjecie.id)}>Pobierz</button>
        </div>
      ))}
    </>
  );
}

export default App;
