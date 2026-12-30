import { useState } from "react";
import "./App.css";
import "bootstrap/dist/css/bootstrap.css";

function App() {
  const [adres, setAdres] = useState("");
  const [login, setLogin] = useState("");
  const [haslo, setHaslo] = useState("");
  const [czyZaznaczone, setCzyZaznaczone] = useState(true);
  const [podsumowanie, setPodsumowanie] = useState(null);

  const handleSubmit = (e) => {
    e.preventDefault();
    setPodsumowanie({
      adres,
      login,
      haslo,
      czyZaznaczone
    })
  };

  return (
    <>
      <div>
        <h1 className="m-3">Menedżer haseł - wykonał Bartosz Kutnik</h1>
        <form onSubmit={(e) => handleSubmit(e)}>
          <div className="form-group m-4">
            <label htmlFor="adres">Adres WWW:</label>
            <input
              value={adres}
              onChange={(e) => setAdres(e.target.value)}
              type="text"
              className="form-control"
              id="adres"
              placeholder="Adres strony WWW"
            />
          </div>
          <div className="form-group m-4">
            <label htmlFor="login">Login:</label>
            <input
              value={login}
              onChange={(e) => setLogin(e.target.value)}
              type="text"
              className="form-control"
              id="login"
              placeholder="Twój login"
            />
          </div>
          <div className="form-group m-4">
            <label htmlFor="haslo">Hasło:</label>
            <input
              value={haslo}
              onChange={(e) => setHaslo(e.target.value)}
              type="password"
              className="form-control"
              id="haslo"
              disabled={czyZaznaczone}
            />
          </div>
          <div className="form-check m-4">
            <input
              checked={czyZaznaczone}
              onChange={(e) => {
                const checked = e.target.checked
                setCzyZaznaczone(checked);
                if(checked){
                  setHaslo("");
                }
              }}
              type="checkbox"
              className="form-check-input"
              id="checkbox"
            />
            <label htmlFor="checkbox" className="form-check-label">
              Wygeneruj hasło
            </label>
          </div>
          <button type="submit" className="btn btn-primary m-2">
            Zapisz
          </button>
        </form>
      </div>
      {podsumowanie && (
        <div>
          <p className="p-2 text-primary lead">Adres: {podsumowanie.adres}</p>
          <p className="p-2">Login: {podsumowanie.login}</p>
          <p className="p-2">{
            podsumowanie.czyZaznaczone ? "Hasło automatycznie generowane" : "Hasło: "+ podsumowanie.haslo}</p>
        </div>
      )}
    </>
  );
}

export default App;
