import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { HttpClient } from '@angular/common/http';
import { Series } from '../model/series.model';
import { Image } from '../model/image.model';
import { Pays, PaysWrapper } from '../model/pays.model';
import { environment } from '../../environments/environment';

import { HttpHeaders } from '@angular/common/http';

const httpOptions = {
  headers: new HttpHeaders({ 'Content-Type': 'application/json' })
};

@Injectable({
  providedIn: 'root'
})
export class SeriesService {
  apiURL: string = environment.apiURL;
  apiURLPays: string = environment.apiURL + "/pays";

  constructor(private http: HttpClient) { }

  listeSeries(): Observable<Series[]> {
    return this.http.get<Series[]>(this.apiURL + "/all");
  }

  consulterSerie(id: number): Observable<Series> {
    const url = `${this.apiURL}/getbyid/${id}`;
    return this.http.get<Series>(url);
  }

  ajouterSerie(serie: Series): Observable<Series> {
    return this.http.post<Series>(this.apiURL + "/addserie", serie);
  }

  updateSerie(serie: Series): Observable<Series> {
    return this.http.put<Series>(this.apiURL + "/updateserie", serie);
  }

  supprimerSerie(id: number) {
    const url = `${this.apiURL}/delserie/${id}`;
    return this.http.delete(url);
  }

  listePays(): Observable<Pays[]> {
    return this.http.get<Pays[]>(this.apiURLPays);
  }

  ajouterPays(pays: Pays): Observable<Pays> {
    return this.http.post<Pays>(this.apiURLPays, pays);
  }

  rechercherParPays(idPays: number): Observable<Series[]> {
    const url = `${this.apiURL}/seriespays/${idPays}`;
    return this.http.get<Series[]>(url);
  }

  rechercherParTitre(titre: string): Observable<Series[]> {
    const url = `${this.apiURL}/seriesByTitre/${titre}`;
    return this.http.get<Series[]>(url);
  }

  uploadImage(file: File, filename: string): Observable<Image> {
    const imageFormData = new FormData();
    imageFormData.append('image', file, filename);
    const url = `${this.apiURL + '/image/upload'}`;
    return this.http.post<Image>(url, imageFormData);
  }

  loadImage(id: number): Observable<Image> {
    const url = `${this.apiURL + '/image/get/info'}/${id}`;
    return this.http.get<Image>(url);
  }

  uploadImageProd(file: File, filename: string, idProd: number): Observable<any> {
    const imageFormData = new FormData();
    imageFormData.append('image', file, filename);
    const url = `${this.apiURL + '/image/uplaodImageProd'}/${idProd}`;
    return this.http.post(url, imageFormData);
  }

  supprimerImage(id: number) {
    const url = `${this.apiURL}/image/delete/${id}`;
    return this.http.delete(url, httpOptions);
  }

  uploadImageFS(file: File, filename: string, idProd: number): Observable<any> {
    const imageFormData = new FormData();
    imageFormData.append('image', file, filename);
    const url = `${this.apiURL + '/image/uploadFS'}/${idProd}`;
    return this.http.post(url, imageFormData);
  }
}
