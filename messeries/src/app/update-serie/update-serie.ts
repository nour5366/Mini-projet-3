import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { SeriesService } from '../services/series.service';
import { Series } from '../model/series.model';
import { Image } from '../model/image.model';
import { Pays } from '../model/pays.model';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-update-serie',
  standalone: true,
  imports: [FormsModule, CommonModule],
  templateUrl: './update-serie.html',
  styleUrl: './update-serie.css'
})
export class UpdateSerieComponent implements OnInit {
  currentSerie = new Series();
  pays: Pays[] = [];
  updatedIdPays!: number;
  myImage!: string;
  uploadedImage!: File;
  isImageUpdated: Boolean = false;

  constructor(private activatedRoute: ActivatedRoute,
              private router: Router,
              private seriesService: SeriesService) { }

  ngOnInit(): void {
    const id = this.activatedRoute.snapshot.params['id'];

    this.seriesService.listePays().
      subscribe((p: any) => {
        this.pays = p;
        console.log(p);
      });

    this.seriesService.consulterSerie(id).
      subscribe(s => {
        this.currentSerie = s;
        this.updatedIdPays = s.pays?.codePays;
        if (this.currentSerie.imagePath) {
          this.myImage = this.seriesService.apiURL + '/image/loadfromFS/' + this.currentSerie.codeSerie;
        }
      });
  }

  onImageUpload(event: any) {
    if (event.target.files && event.target.files.length) {
      this.uploadedImage = event.target.files[0];
      this.isImageUpdated = true;
      const reader = new FileReader();
      reader.readAsDataURL(this.uploadedImage);
      reader.onload = () => { this.myImage = reader.result as string; };
    }
  }

  onAddImageProduit() {
    if (this.uploadedImage) {
      this.seriesService
        .uploadImageProd(this.uploadedImage, this.uploadedImage.name, this.currentSerie.codeSerie)
        .subscribe((img: Image) => {
          if (!this.currentSerie.images)
             this.currentSerie.images = [];
          this.currentSerie.images.push(img);
        });
    } else {
      alert("Veuillez d'abord sélectionner une image.");
    }
  }

  supprimerImage(img: Image) {
    let conf = confirm("Etes-vous sûr ?");
    if (conf)
      this.seriesService.supprimerImage(img.idImage).subscribe(() => {
        //supprimer image du tableau currentSerie.images
        const index = this.currentSerie.images.indexOf(img, 0);
        if (index > -1) {
          this.currentSerie.images.splice(index, 1);
        }
      });
  }

  updateSerie() {
    this.currentSerie.pays = this.pays.find(p => p.codePays == this.updatedIdPays)!;

    if (this.isImageUpdated) {
      this.seriesService
        .uploadImageFS(this.uploadedImage, this.uploadedImage.name, this.currentSerie.codeSerie)
        .subscribe(() => {
          this.currentSerie.imagePath = this.currentSerie.codeSerie + ".jpg";
          this.seriesService.updateSerie(this.currentSerie).subscribe(() => {
            this.router.navigate(['series']);
          });
        });
    } else {
      this.seriesService.updateSerie(this.currentSerie).subscribe(() => {
        this.router.navigate(['series']);
      });
    }
  }

}
