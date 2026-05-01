import { Pays } from './pays.model';
import { Image } from './image.model';

export class Series {
    codeSerie! : number;
    titreSerie! : string;
    nombreEpisodes! : number;
    dateLancement! : Date;
    pays! : Pays;
    image! : Image;
    images!: Image[];
    imageStr!: string;
    imagePath!: string;
}

