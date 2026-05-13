import { Component, OnInit } from '@angular/core';
import Keycloak from 'keycloak-js';
import { User } from '../model/user.model';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-user-profile',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './user-profile.component.html',
  styleUrls: ['./user-profile.component.css']
})
export class UserProfileComponent implements OnInit {
  user: User | undefined;

  constructor(private readonly keycloak: Keycloak) {}

  async ngOnInit() {
    if (this.keycloak?.authenticated) {
      const profile = await this.keycloak.loadUserProfile();
      this.user = new User();
      this.user.name = `${profile?.firstName} ${profile.lastName}`;
      this.user.email = profile?.email || '';
      this.user.username = profile?.username || '';
    }
  }
}
