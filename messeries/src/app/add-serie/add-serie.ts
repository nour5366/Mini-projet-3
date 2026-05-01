import { Component, OnInit } from '@angular/core';
import { Series } from '../model/series.model';
import { Image } from '../model/image.model';
import { SeriesService } from '../services/series.service';
import { Router } from '@angular/router';
import { Pays } from '../model/pays.model';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-add-serie',
  standalone: true,
  imports: [FormsModule, CommonModule],
  templateUrl: './add-serie.html',
  styleUrl: './add-serie.css'
})
export class AddSerieComponent implements OnInit {
  newSerie = new Series();
  pays: Pays[] = [];
  newIdPays!: number;

  uploadedImage!: File;

  myImage: any;

  constructor(private seriesService: SeriesService, private router: Router) { }

  ngOnInit(): void {
    this.seriesService.listePays().
      subscribe((p: any) => {
        this.pays = p;
        console.log(p);
      });
  }

  onImageUpload(event: any) {
    this.uploadedImage = event.target.files[0];
    var reader = new FileReader();
    reader.readAsDataURL(this.uploadedImage);
    reader.onload = (_event) => { this.myImage = reader.result; }
  }

  ajouterSerie() {
    if (!this.uploadedImage) {
      alert("Veuillez sélectionner une image !");
      return;
    }
    this.newSerie.pays = this.pays.find(p => p.codePays == this.newIdPays)!;
    this.seriesService.ajouterSerie(this.newSerie).subscribe((serie) => {
      this.seriesService
        .uploadImageFS(this.uploadedImage, this.uploadedImage.name, serie.codeSerie)
        .subscribe(() => {
          this.router.navigate(['series']);
        });
    });
  }
}
